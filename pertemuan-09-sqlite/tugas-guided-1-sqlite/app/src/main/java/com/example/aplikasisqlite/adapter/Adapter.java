package com.example.aplikasisqlite.adapter;

import android.content.Context;
import android.view.*;
import android.widget.*;
import com.example.aplikasisqlite.R;
import com.example.aplikasisqlite.model.Data;
import java.util.List;

public class Adapter extends BaseAdapter {
    private Context context;
    private List<Data> items;

    public Adapter(Context context, List<Data> items) {
        this.context = context;
        this.items = items;
    }

    public int getCount() { return items.size(); }
    public Object getItem(int i) { return items.get(i); }
    public long getItemId(int i) { return i; }

    public View getView(int i, View view, ViewGroup parent) {
        if (view == null)
            view = LayoutInflater.from(context).inflate(R.layout.list_row, parent, false);

        TextView txtId = view.findViewById(R.id.txt_id);
        TextView txtNama = view.findViewById(R.id.txt_nama);
        TextView txtAlamat = view.findViewById(R.id.txt_alamat);

        Data data = items.get(i);
        txtId.setText(data.getId());
        txtNama.setText(data.getNama());
        txtAlamat.setText(data.getAlamat());

        return view;
    }
}
