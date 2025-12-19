package com.example.toolrentalapp01;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    List<Order> orderList;

    public OrderAdapter(List<Order> orderList) {
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);
        holder.toolName.setText(order.getToolName());
        holder.userName.setText(order.getUserName());
        holder.rentalDate.setText(order.getRentalDate());
        holder.returnDate.setText(order.getReturnDate());
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView toolName, userName, rentalDate, returnDate;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            toolName = itemView.findViewById(R.id.tool_name);
            userName = itemView.findViewById(R.id.user_name);
            rentalDate = itemView.findViewById(R.id.rental_date);
            returnDate = itemView.findViewById(R.id.return_date);
        }
    }
}
