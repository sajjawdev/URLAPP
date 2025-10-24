package com.example.appurl;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class UrlAdapter extends BaseAdapter {

    public interface ActionListener {
        void onUpdate(int position);
        void onDelete(int position);
        void onOpen(int position);
    }

    private Context context;
    private List<String> items;
    private ActionListener listener;

    public UrlAdapter(Context c, List<String> items, ActionListener l) {
        this.context = c;
        this.items = items;
        this.listener = l;
    }

    @Override
    public int getCount() { return items.size(); }

    @Override
    public Object getItem(int position) { return items.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null)
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);

        TextView tvUrl = convertView.findViewById(R.id.tvUrl);
        Button btnUpdate = convertView.findViewById(R.id.btnUpdate);
        Button btnDelete = convertView.findViewById(R.id.btnDelete);

        tvUrl.setText(items.get(position));

        tvUrl.setOnClickListener(v -> listener.onOpen(position));
        btnUpdate.setOnClickListener(v -> listener.onUpdate(position));
        btnDelete.setOnClickListener(v -> listener.onDelete(position));

        return convertView;
    }
}