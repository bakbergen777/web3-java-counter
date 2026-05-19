package com.example;

import com.example.contracts.Counter;
import java.math.BigInteger;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import org.web3j.tx.gas.DefaultGasProvider;

public class App {
    public static void main(String[] args) throws Exception {
        String rpcUrl = System.getenv().getOrDefault("RPC_URL", "http://127.0.0.1:8545");
        String privKey = System.getenv().getOrDefault("PRIVATE_KEY",
            "0xac0974bec39a17e36ba4a6b4d238ff944bacb478cbed5efcae784d7bf4f2ff80"); // local only
        String addr = System.getenv().getOrDefault("COUNTER_ADDR",
            "0x5FbDB2315678afecb367f032d93F642f64180aa3"); // your deployed Counter

        Web3j web3 = Web3j.build(new HttpService(rpcUrl));
        Credentials creds = Credentials.create(privKey);

        System.out.println("RPC: " + rpcUrl);
        System.out.println("Account: " + creds.getAddress());
        System.out.println("Counter at: " + addr);

        // Attach to existing contract (no redeploy)
        Counter counter = Counter.load(addr, web3, creds, new DefaultGasProvider());

        BigInteger before = counter.x().send();
        System.out.println("x before = " + before);

        counter.incBy(BigInteger.valueOf(7)).send();

        BigInteger after = counter.x().send();
        System.out.println("x after  = " + after);

        web3.shutdown();
    }
}
