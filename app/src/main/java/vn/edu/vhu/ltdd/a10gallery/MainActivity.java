package vn.edu.vhu.ltdd.a10gallery;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "A10_231A290074";

    public static final String EXTRA_VI_TRI = "extra_vi_tri";

    public static final List<Integer> ANH = new ArrayList<>(Arrays.asList(
            R.drawable.anh1, R.drawable.anh2, R.drawable.anh3, R.drawable.anh4,
            R.drawable.anh5, R.drawable.anh6, R.drawable.anh7, R.drawable.anh8
    ));

    private final List<String> chuThich = new ArrayList<>();
    private AnhAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        lamMoiChuThich();

        RecyclerView rv = findViewById(R.id.rvAnh);
        // NC2: StaggeredGridLayoutManager cho lưới so le
        rv.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
        rv.setHasFixedSize(true);

        adapter = new AnhAdapter(ANH, chuThich, viTri -> {
            Log.d(TAG, "Mở ảnh lớn tại vị trí " + viTri);
            Intent i = new Intent(this, ViewerActivity.class);
            i.putExtra(EXTRA_VI_TRI, viTri);
            startActivity(i);
        }, viTri -> {
            // NC4: Xóa ảnh dùng notifyItemRemoved
            if (viTri >= 0 && viTri < ANH.size()) {
                ANH.remove(viTri);
                chuThich.remove(viTri);
                adapter.notifyItemRemoved(viTri);
                adapter.notifyItemRangeChanged(viTri, ANH.size());
                Toast.makeText(this, "Đã xóa ảnh", Toast.LENGTH_SHORT).show();
            }
        });
        rv.setAdapter(adapter);

        findViewById(R.id.btnDoiCot).setOnClickListener(v -> {
            StaggeredGridLayoutManager lm = (StaggeredGridLayoutManager) rv.getLayoutManager();
            if (lm == null) return;
            int span = lm.getSpanCount() == 2 ? 3 : 2;
            lm.setSpanCount(span);
            Toast.makeText(this, "Đang hiển thị " + span + " cột (Staggered)", Toast.LENGTH_SHORT).show();
        });
    }

    private void lamMoiChuThich() {
        chuThich.clear();
        for (int i = 0; i < ANH.size(); i++) {
            chuThich.add(getString(R.string.anh_so, i + 1));
        }
    }
}
