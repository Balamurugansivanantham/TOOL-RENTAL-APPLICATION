package com.example.toolrentalapp01;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PaymentAdapter extends RecyclerView.Adapter<PaymentAdapter.PaymentViewHolder> {

    private List<Payment> paymentList;

    public PaymentAdapter(List<Payment> paymentList) {
        this.paymentList = paymentList;
    }

    @NonNull
    @Override
    public PaymentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_payment, parent, false);
        return new PaymentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PaymentViewHolder holder, int position) {
        Payment payment = paymentList.get(position);
        holder.amountText.setText("Amount: ₹" + payment.getAmount());
        holder.methodText.setText("Method: " + payment.getMethod());
        holder.referenceText.setText("Ref: " + payment.getReference());
        holder.dateText.setText("Date: " + payment.getDate());
    }

    @Override
    public int getItemCount() {
        return paymentList.size();
    }

    static class PaymentViewHolder extends RecyclerView.ViewHolder {
        TextView amountText, methodText, referenceText, dateText;

        public PaymentViewHolder(@NonNull View itemView) {
            super(itemView);
            amountText = itemView.findViewById(R.id.payment_amount);
            methodText = itemView.findViewById(R.id.payment_method);
            referenceText = itemView.findViewById(R.id.payment_reference);
            dateText = itemView.findViewById(R.id.payment_date);
        }
    }
}
