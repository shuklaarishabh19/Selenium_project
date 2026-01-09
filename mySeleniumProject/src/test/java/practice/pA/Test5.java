package practice.pA;

import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;

public class Test5 {

    public static void main(String[] args) {
        int[] arr = {1,3,3,6,4};
        int requiredSum = 10;
        int len=arr.length;
        HashMap<Integer,Integer> mpp = new HashMap<>();   // value -> index
        for (int i=0;i<len;i++){
            mpp.put(arr[i],i);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for(Integer key:mpp.keySet()){
            int num1 = key;
            int leftSum = requiredSum-num1;
            if(mpp.containsKey(leftSum)&& mpp.get(leftSum)!=mpp.get(num1)){
                List<Integer> temp = new ArrayList<>();
                temp.add(num1,leftSum);
                ans.add(temp);
            }
        }

        for (List<Integer> list:ans){
            System.out.println(list);
        }

    }




     String x= "table[@id='iphoneTable']//tbody//tr//td[text()='iPhone 15 Pro]::following-sibling//td[contains(text()='Rs']";

    public String getPrice(String phoneName){
        WebDriver driver = new ChromeDriver();
        By price = By.xpath("table[@id='iphoneTable']//tbody//tr//td[text()='"+phoneName+"']::following-sibling//td[contains(text()='Rs']");


        return driver.findElement(price).getText();
    }



    public void printRequiredDataFromResponse(Response response){

        JSONObject jsonObject = new JSONObject(response.getBody().asString());

        JSONArray jsonArray = jsonObject.getJSONArray("Inventory");

        JSONObject jsonObject1 = jsonArray.getJSONObject(0);

        String ans = jsonObject1.getString("mobileName;");





    }

}
