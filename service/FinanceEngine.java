package service;

import model.Customer;
import java.util.*;

public class FinanceEngine {

    private final List<Customer> customerRegistry = new ArrayList<>();
    private final Map<Integer, Customer> customerIndex = new HashMap<>();
    private final Set<Integer> processedTransactions = new HashSet<>();
    private final TreeMap<Long, String> transactionLedger = new TreeMap<>();

    public void registerCustomer(Customer customer) {
        customerRegistry.add(customer);
        customerIndex.put(customer.getCustomerId(), customer);
    }

    public synchronized void executeTransaction(
            int transactionId,
            int customerId,
            double amount,
            String type
    ) {

        if (processedTransactions.contains(transactionId)) {
            return;
        }

        processedTransactions.add(transactionId);
        Customer customer = customerIndex.get(customerId);

        if (customer == null) return;

        if ("CREDIT".equalsIgnoreCase(type)) {
            customer.credit(amount);
        } else if ("DEBIT".equalsIgnoreCase(type)) {
            customer.debit(amount);
        }

        transactionLedger.put(
                System.currentTimeMillis(),
                "TXN#" + transactionId +
                        " | " + customer.getName() +
                        " | " + type +
                        " | " + amount
        );
    }

    public void printCustomerSnapshot() {
        for (Customer c : customerRegistry) {
            System.out.println(
                    c.getName() + " | Balance: " + c.getBalance()
            );
        }
    }

    public void printLedger() {
        transactionLedger.forEach((k, v) -> System.out.println(v));
    }
}

