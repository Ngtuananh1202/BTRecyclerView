package com.example.btrecyclerview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements SelectListener {

    RecyclerView recyclerView;
    CustomAdapter adapter;
    List<MyModel> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        dataList = createSampleData();

        adapter = new CustomAdapter(dataList, this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private List<MyModel> createSampleData() {
        List<MyModel> list = new ArrayList<>();

        list.add(new MyModel("Nguyễn Văn A", 25, "Học sinh", R.drawable.avatar_nguyenvana));
        list.add(new MyModel("Lê Thị B", 22, "Sinh viên", R.drawable.avatar_lethib));
        list.add(new MyModel("Trần Thị C", 21, "Lập trình viên", R.drawable.avatar_tranthic));
        list.add(new MyModel("Ronaldo", 28, "Cầu thủ bóng đá", R.drawable.avatar_ronaldo));
        list.add(new MyModel("Messi", 24, "Cầu thủ bóng đá", R.drawable.avatar_messi));
        list.add(new MyModel("Faker", 26, "Tuyển thủ", R.drawable.avatar_faker));
        list.add(new MyModel("Oner", 35, "Tuyển thủ", R.drawable.avatar_oner));
        list.add(new MyModel("Gumayusi", 104, "Tuyển thủ", R.drawable.avatar_gumayusi));
        list.add(new MyModel("Doran", 24, "Tuyển thủ", R.drawable.avatar_doran));
        list.add(new MyModel("Keria", 40, "Tuyển thủ", R.drawable.avatar_keria));
        return list;
    }

    @Override
    public void onItemClicked(MyModel model) {
        Toast.makeText(this, "Bạn đã click vào: " + model.getName() + " (" + model.getNumber() + ") - " + model.getStatus(), Toast.LENGTH_SHORT).show();
    }
}