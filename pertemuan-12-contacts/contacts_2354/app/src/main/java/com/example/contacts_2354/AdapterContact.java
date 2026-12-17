package com.example.contacts_2354;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class AdapterContact extends ArrayAdapter<ModelContact> {

    private final Activity context;
    private final List<ModelContact> contacts;          // List yang ditampilkan
    private final List<ModelContact> allContacts;       // List asli untuk filtering

    public AdapterContact(Activity context, int resource, List<ModelContact> contacts) {
        super(context, resource, contacts);
        this.context = context;
        this.contacts = new ArrayList<>(contacts);      // list ditampilkan
        this.allContacts = new ArrayList<>(contacts);   // backup untuk filter
    }

    static class ViewHolder {
        TextView nama;
        TextView phone;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        View row = convertView;

        if (row == null) {
            LayoutInflater inflater = context.getLayoutInflater();
            row = inflater.inflate(R.layout.activity_contact, parent, false);

            holder = new ViewHolder();
            holder.nama = row.findViewById(R.id.tvNama);
            holder.phone = row.findViewById(R.id.tvTelpon);
            row.setTag(holder);
        } else {
            holder = (ViewHolder) row.getTag();
        }

        ModelContact contact = contacts.get(position);
        holder.nama.setText(contact.getNama());
        holder.phone.setText(contact.getPhone());

        return row;
    }

    @Override
    public int getCount() {
        return contacts.size();
    }

    @Override
    public ModelContact getItem(int position) {
        return contacts.get(position);
    }

    @Override
    public Filter getFilter() {
        return new Filter() {

            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                List<ModelContact> filtered = new ArrayList<>();
                if (constraint == null || constraint.length() == 0) {
                    filtered.addAll(allContacts);
                } else {
                    String filterPattern = constraint.toString().toLowerCase().trim();
                    for (ModelContact item : allContacts) {
                        if (item.getNama().toLowerCase().contains(filterPattern)) {
                            filtered.add(item);
                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = filtered;
                return results;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                contacts.clear();
                contacts.addAll((List<ModelContact>) results.values);
                notifyDataSetChanged();
            }
        };
    }
}
