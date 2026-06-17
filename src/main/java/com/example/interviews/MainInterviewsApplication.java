package com.example.interviews;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;


@SpringBootApplication
public class MainInterviewsApplication {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

    }

    public static void main(String[] args) {

        SpringApplication.run(MainInterviewsApplication.class, args);
    }

    //Abstract:longestSubstringNoMoreThanKCharsDuplicated
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(n), THETA(n) (we remove non needed chars)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: yes For Optimization: yes
    //Example data to test: ABAAAC, 2
    //Output: 4
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //Duplicated implies one original + x duplicated. So if k=2, result will contain three A
    public static void longestSubstringNoMoreThanKCharsDuplicated(String s, int k) {
        int maxLen = 0, left = 0;
        int duplicates = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            if (map.get(c) > 1) {
                duplicates++;
            }
            while (duplicates > k) {
                char l = s.charAt(left);
                if (map.get(c) > 1) duplicates--;
                map.put(l, map.get(l) - 1);
                if (map.get(l) == 0) map.remove(l);
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("maxLen" + maxLen);
    }

    //Abstract: longestSubstringNoMoreThanKApparitions
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(n), THETA(n)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: yes For Optimization: yes
    //Example data to test: ABAAAC, 2
    //Output: 3
    //Documentation Quality: 100$
    //Trustable: yes
    //Additional data or observations:
    //Apparitions is not the same than duplicates, apparitions is the total char appsaritions
    //not +1 as duplicated algorithm
    public static void longestSubstringNoMoreThanKApparitions(String s, int k) {
        int maxLen = 0, left = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            while (map.get(c) > k) {
                char l = s.charAt(left);
                map.put(l, map.get(l) - 1);
                if (map.get(l) == 0) map.remove(l);
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("MaxLen: " + maxLen);
    }

    //Abstract: longestSubstringNoMoreThanKCharsDuplicatedBRUTEFORCE
    //Efficacy: 100%
    //Time Efficiency: O(n^2)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: bruteforce
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: yes For Optimization: no
    //Example data to test: ABAAAC, 2
    //Output: 4
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //The typical bruteforce pattern is, two fors, a data structure to count between the two
    //fors, adding char to map, an invalid condition to use break, and a Math.max
    public static void longestSubstringNoMoreThanKCharsDuplicatedBRUTEFORCE(String s, int k) {

        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> map = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                map.put(c, map.getOrDefault(c, 0) + 1);
                if (map.get(c) > k+1) break;
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }
        System.out.println("MaxLen: " + maxLen);
    }

    //Abstract: longestSubstringNoMoreThanKApparitionsBRUTEFORCE
    //Efficacy: 100%
    //Time Efficiency: O(n^2)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: bruteforce
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: no  For Optimization: no
    //Example data to test: ABAAAC, 2
    //Output: 3
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations: NA
    public static void longestSubstringNoMoreThanKApparitionsBRUTEFORCE(String s, int k) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> map = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                map.put(c, map.getOrDefault(c, 0) + 1);
                if (map.get(c) > k) break;
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }
        System.out.println("MaxLen: " + maxLen);
    }

    //Abstract: longestSubStrWithKChanges
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: yes For Optimization: yes
    //Example data to test: AABAC, k=1
    //Output: 4
    //Documentation Quality:100%
    //Trustable: yes
    //Additional data or observations:
    //the maxFreqChar uses Math.max(maxFreqChar, map.get(c);
    public static void longestSubStrWithKChanges(String s, int k) {
        int maxLen = 0, left = 0, maxFreqChar = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            maxFreqChar = Math.max(maxFreqChar, map.get(c));
            if ((right - left + 1) - maxFreqChar > k) {
                char l = s.charAt(left);
                map.put(l, map.get(l) - 1);
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("MaxLen: " + maxLen);

    }

    //Abstract: longestSubStrWithKChangesBRUTEFORCE
    //Efficacy: 100%
    //Time Efficiency: O(n^2)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: bruteforce
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: no For Optimization: yes
    //Example data to test:AABAC, k=1
    //Output: 4
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //Remember that usually the invalid condition that bruteforce uses is the same than
    //sliding window, but with a break
    public static void longestSubStrWithKChangesBRUTEFORCE(String s, int k) {

        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> map = new HashMap<>();
            int maxCharFreq = 0;
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                map.put(c, map.getOrDefault(c, 0) + 1);
                maxCharFreq = Math.max(maxCharFreq, map.get(c));
                if ((j - i + 1) - maxCharFreq > k) break;
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }
        System.out.println("MaxLen: " + maxLen);
    }

    //Abstract: longestSubStrWithNoCharsRepeated
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: B+
    //Best Version?: For interviews:  yes For Optimization: yes
    //Example data to test:abba
    //Output: 2
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //we call this seen algorithm, use hashet is good because we need no repetitions
    public static void longestSubStrWithNoCharsRepeated(String s) {
        int maxLen = 0, left = 0;
        Set<Character> seen = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while(seen.contains(c)){
                char l = s.charAt(left);
                seen.remove(l);
                left++;
            }
            seen.add(c);
            maxLen = Math.max(maxLen, right-left+1);
        }
        System.out.println("maxLen: "+maxLen);
    }

    //Abstract: longestSubStrWithNoCharsRepeatedBRUTEFORCE
    //Efficacy: 100%
    //Time Efficiency:O(n^2)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: bruteforce
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: no  For Optimization: no
    //Example data to test: abba
    //Output: 2
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations: NA
    public static void longestSubStrWithNoCharsRepeatedBRUTEFORCE(String s){

        int maxLen = 0;
        for(int i=0;i<s.length();i++){
            Set<Character> seen = new HashSet<>();
            for(int j=i;j<s.length();j++){
                char c = s.charAt(j);
                if(seen.contains(c)) break;
                seen.add(c);
                maxLen = Math.max(maxLen, j-i+1);
            }
        }
        System.out.println("MaxLen: "+maxLen);
    }


    public static void longestSubstringAtMostKSameChars(String s, int k){

        int left=0;
        int maxLen=0;
        Map<Character, Integer> map = new HashMap();
        for(int right=0;right<s.length();right++){
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0)+1);
            while(map.get(c) > k){//para cualquier caracter si tine mas de k iguales
                char l = s.charAt(left);
                map.put(l, map.get(l)-1);
                if(map.get(l) == 0) map.remove(l);
                left++;
            }
            maxLen = Math.max(maxLen, right-left+1);
        }
        System.out.println("maxLen: "+maxLen);
    }

    //Abstract: findAllAnagrams in a string
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(n), THETA(c)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: yes  For Optimization: yes
    //Example data to test: akslilnetssjdkotnelissmdnlentssi, lisstem
    //Output: ilnetss,
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:NA
    public static void findAllAnagrams(String s1, String s2){

        int left=0;
        List<String> prospects = new ArrayList<>();
        Map<Character, Integer> s2Freqs = new HashMap<>();
        for(int i=0;i<s2.length();i++){
            s2Freqs.put(s2.charAt(i),
                    s2Freqs.getOrDefault(s2.charAt(i), 0)+1);
        }
        Map<Character, Integer> windowFreqs = new HashMap<>();
        for(int right=0;right<s1.length();right++){
            char c = s1.charAt(right);
            windowFreqs.put(c, windowFreqs.getOrDefault(c,0)+1);
            while((right-left+1) > s2.length()){
                char l = s1.charAt(left);
                windowFreqs.put(l, windowFreqs.get(l)-1);
                if(windowFreqs.get(l) == 0) windowFreqs.remove(l);
                left++;
            }
            if(windowFreqs.equals(s2Freqs))
                prospects.add(s1.substring(left, right+1));

        }
        for(String s : prospects)
            System.out.println(s);
    }



    //Abstract: shortest Substring in s1 ContainingAllChars of s2
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(c) (ascii 128), aunque for sea n, el mapa para este caso no pasa de 26
    //mayus
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: A+
    //Best Version?: For interviews: yes, but difficult For Optimization: yes
    //Example data to test: ADOBECODEBANC, ABC
    //Output: BANC
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //read comments
    //En este algoritmo aparte de la condición de invalidez de la ventana administramos
    //otra variable llamada formed, que es los caracteres validos de s2 ya existentes en window

    //ESTE ALGORITMO SE PUEDE HACER POR FUERZA BRUTA, UN ORDEN DE MAGNITUD MÁS COMPLEJO
    //PERO MÁS FÁCIL DE REDACTAR
    public static String shortestSubstringContainingAllCharsP1(String s1, String s2){

        int formed=0;
        int required=s2.length();
        int minLen = Integer.MAX_VALUE;
        int minStart=0;
        int left=0;
        Map<Character, Integer> need = new HashMap<>();
        for(char c: s2.toCharArray()){
            need.put(c, need.getOrDefault(c,0)+1);
        }
        Map<Character, Integer> window = new HashMap<>();
        for(int right=0;right<s1.length();right++){
            char c = s1.charAt(right);
            window.put(c, window.getOrDefault(c,0)+1);//Para alfabetos acotados
            //como ascii la memoria de este mapa O(c)
            //El intValue es autounboxing porque convierte Integer a int, aunque es innecesario
            //porque al ser contexto numérico el autounboxing se hace solo. Además, usar
            //equals() u Objects.equals(,). Si hay posibilidad de null en el segundo caso es
            //mejor.
            //Si el caracter existe en need es relevante, aquí solo nos importan los
            //relevantes, y el valor en need para ese char es el mismo que en la window
            //actual, eso forma un caracter válido. Incluso si se repite el char, el for va a ir incremen-
            //tando uno a la vez.
            if(need.containsKey(c) && need.get(c).intValue() == window.get(c).intValue())
                formed++;
            while(formed==required){//while porque pueden haber varios que sacar a la izquierda
                int len = right-left+1;//como es ventana valida extraemos el tamaño
                if(len<minLen){//si el tamaño de la ventana actual es menor que la anterior
                    //actualizamos minLen que es la longitud minima actual
                    // y minstart que es el inicio de la ventana minima actual a left
                    minLen=len;
                    minStart = left;
                }
                char l = s1.charAt(left);
                window.put(l, window.get(l)-1);//sacamos el caracter de la izquierda
                //como explicamos arriba, si es relevante y lo sacamos tenemos formado
                //uno menos que es relevante, así que le hacemos -- al contador formed.

                //El siguiente remove es seguro siempre porque primero se agrega el caracter
                //pero ojo, si en algún algoritmo llamas el get con un caracter removido
                //te va a dar NPE, hay que tener cuidado con eso.
                //En este caso es ventajoso porque remueves memoria con esa instrucción
                //también. Además el uso de getOrDefault hace siempre seguro un get.
                if(window.get(l) == 0) window.remove(l);
                //si es relevante      y   el valor del de la ventana es menor que el need
                //(es decir ya no lo tiene, tienes un formed menos, hacemos formed--)
                if(need.containsKey(l) && (window.getOrDefault(l,0) < need.get(l)))
                    formed--;
                left++;//siempre al sacar avanzamos left.
            }

        }

        //Si minLen sigue estando en MAX_VALUE, no encontró una ventana valida con los
        //caracteres validos, entonces regresamos string null. Si sí hay ventana válida
        //regresamos el substring que inicia en en el minStart que es el inicio de la ventana
        //válida más chica posible, menos el minLen que es la longitud mínima encontrada
        //Asi si tenemos ADOBECODEBANC, y ABC, la ventana mínima es BANC,
        // o sea substring(9, 9+4) = s.substring(9, 13)= BANC
        // Inicio    Fin
        return minLen == Integer.MAX_VALUE ? "" : s1.substring(minStart, minStart+minLen);
    }

    //Before algorithm practice, 100/100 correct.
    public static String shortestSubstringContainingAllCharsPRACTICE1(String s, String t){

        int formed=0;
        int required=t.length();
        int minStart=0;
        int minLen= Integer.MAX_VALUE;
        int left=0;
        Map<Character, Integer> need  = new HashMap();
        for(char c : t.toCharArray()){
            need.put(c, need.getOrDefault(c,0)+1);
        }
        Map<Character, Integer> window = new HashMap<>();
        for(int right=0;right<s.length();right++){
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0)+1);
            if(need.containsKey(c) && (window.get(c).equals(need.get(c)))) formed++;
            while(formed==required){//BE CAREFUL HERE IS WHILE NOT IF
                int len=right-left+1;
                if(len < minLen){
                    minLen=len;
                    minStart=left;
                }
                char l = s.charAt(left);
                window.put(l, window.get(l)-1);
                if(window.get(l)==0) window.remove(l);

                //si es relevante      y   el valor del de la ventana es menor que el need
                //(es decir ya no lo tiene, tienes un formed --)
                if(need.containsKey(l) && (window.getOrDefault(l,0) < need.get(l))) formed--;
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart+minLen);
    }

    public static void longestSubstringContainingAllS2Chars(String s1, String s2){
        int maxLen=0;
        int left=0;
        Map<Character, Integer> s2Freqs = new HashMap<>();
        for(char c : s2.toCharArray()){
            s2Freqs.put(c, s2Freqs.getOrDefault(c,0)+1);
        }
        Map<Character, Integer> map = new HashMap<>();
        for(int right=0;right<s1.length();right++){
            char c = s1.charAt(right);
            map.put(c, map.getOrDefault(c,0)+1);
            switch(compareMaps(map, s2Freqs)){
                case 1: //m1<m2
                    continue;
                case 2://m1==m2
                    maxLen=Math.max(maxLen, right-left+1);
                    break;
                case 3://m1>m2
                    char l = s1.charAt(left);
                    map.put(l, map.get(l)-1);
                    if(map.get(l)-1 == 0) map.remove(l);
                    left++;
                    break;
                default:
                    throw new IllegalStateException("Invalid State.");

            }
        }
        System.out.println("maxLen: "+maxLen);
    }

    public static int compareMapsV1(Map<Character, Integer> m1, Map<Character, Integer> m2){

        for(var tuple: m1.entrySet()){//m1<m2
            if(tuple.getValue() < m2.get(tuple.getKey())) return 1;
        }

        for(var tuple: m1.entrySet()){//m1<m2
            if(tuple.getValue() > m2.get(tuple.getKey())) return 3;
        }
        return 2;
    }
    //************* ALL OF THESE ALGS SHOULD BE IMPLEMENTED SW AND BF

    public static void shortestSubstringContainingAllCharsBRUTEFORCE(String s){
    }

    public static void longestSubstringContainingOnlyCharsOfS2(String s1, String s2){
        int left=0;
        int maxLen=0;
        Map<Character, Integer> s2Freqs = new HashMap<>();
        for(int i=0;i<s2.length();i++){
            s2Freqs.put(s2.charAt(i), s2Freqs.getOrDefault(s2.charAt(i),0)+1);
        }
        for(int right=0;right<s1.length();right++){
            char c = s1.charAt(right);
            if(!s2Freqs.containsKey(c)){
                left = right+1;//forma correcta de cortar segmentos completos a la izquierda invalidos
                //sin el +1 el left no avanza al siguiente caracter
            }
            maxLen = Math.max(maxLen, right-left+1);
        }
        System.out.println("maxLen: "+maxLen);
    }


    public static void longestIncreasingSubsequenceLIS(int[] nums){
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        for(int i=0;i<n;i++){
            for(int j=0; j<i;j++){
                if (nums[j] < nums[i]){
                    dp[i] = Math.max(dp[i], dp[j+1]);
                }
            }
        }
        int max=0;
        for(int i : dp){
            if(i>max) max=i;
        }
        System.out.println("Max LIS: "+max);
    }

    public static List<Integer> greedyCoinChange(int[] coins, int amount){

        Arrays.sort(coins);
        List<Integer> coinsUsed = new ArrayList<>();
        for(int i=coins.length;i>0;i--){
            if(amount <= coins[i]){
                amount-=coins[i];
                coinsUsed.add(coins[i]);
            }
        }
        if(amount != 0)
            throw new IllegalArgumentException("Cannot give exact change");

        return coinsUsed;
    }

    public static int binarySearchOrderedP1(int[] nums, int target){

        int left=0;
        int right=nums.length-1;
        Arrays.sort(nums);
        while(left<=right){

            int mid = left + (right-left+1);
            if(nums[mid] == target) return target;
            else if(target < nums[mid]){
                left = mid+1;
            }
            else right=mid-1;
        }
        return -1;
    }

    public static void dfsP1(String s, int index, String actual){
        if(index == s.length()){
            System.out.println(actual);
            return;
        }
        dfsP1(s, index+1, actual);
        dfsP1(s, index+1, actual+s.charAt(index));
    }



    public static void lcs(String a, String b){
        List<String> aHistory = new ArrayList<>();
        List<String> bHistory = new ArrayList<>();
        dfs_mod(a,0, "", aHistory);
        dfs_mod(b,0, "", bHistory);
        List<String> same = compareSubSeqsListsReturnSame(aHistory, bHistory);
        int max=0;
        List<String> commons = new ArrayList<>();
        for(String s : same){
            if(s.length() > max){
                max=s.length();
            }
        }
        for(String s : same){
            if(s.length() == max){
                commons.add(s);
            }
        }
        for(String s : commons){
            System.out.println(s);
        }
        System.out.println("end*******");
    }


    public static void dfs_mod(String s, int index, String actual, List<String> history){
        if(index == s.length()){
            //System.out.println(actual);
            history.add(actual);
            return;
        }
        dfs_mod(s, index+1, actual, history);
        dfs_mod(s, index+1, actual+s.charAt(index), history);
    }

    public static List<String> compareSubSeqsListsReturnSame(List<String> aHis,
                                                             List<String> bHis) {
        List<String> common = new ArrayList<>();
        for (int i = 0; i < aHis.size(); i++) {
            for (int j = 0; j < bHis.size(); j++) {
                if (aHis.get(i).equals(bHis.get(j))) {
                    common.add(aHis.get(i));
                    break;
                }

            }

        }
        return  common;
    }
    public static void simplelinkedListPrinter(ListNode initialNode, Integer tag) {

        System.out.println("Linked list: " + tag);
        while (initialNode != null) {
            System.out.print(initialNode.val + "->");
            initialNode = initialNode.next;
        }
        System.out.println(" {null node}");
    }

    public static int longestSubStringLengthNonRepeatingChars(String s) {

        List<String> prospectStrings = new ArrayList<>();
        int[] last = new int[128];//128 ascii chars
        Arrays.fill(last, -1);

        int left = 0, max = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            if (last[c] >= left) {//?

                left = last[c] + 1;
            }
            String prospectString = s.substring(left, right + 1);
            prospectStrings.add(prospectString);

            last[c] = right;
            max = Math.max(max, right - left + 1);

        }
        System.out.println("Max size: " + max);
        System.out.println("Answers: " + prospectStrings);
        return max;

//        Example with "abba": with longestSubStringLengthNonRepeatingChars
//
//        Step	right	char	last[char]	left	Action	    max
//        0	    0	    'a'	    -1	        0	    no repeat	1
//        1	    1	    'b'	    -1	        0	    no repeat	2                       max
//        2	    2	    'b'	    1	        0	    repeat found → left = 1 + 1 = 2	    2
//        3	    3	    'a'	    0	        2	    last['a']=0 < left=2 → ignore	    2 -> final result with abba

    }

    public static void longestSubStringLengthNonRepeatingCharsPractice1(String s) {


        int[] last = new int[128];// this array is need so it contains the last apparition of the char c. It has 128 spaces
        //so it can contain all 128 ascii chars, as string s could contain any ascii char.
        //The last apparition is determined by the index=right value, which will ask for all the elements in the string
        //if for example, a is repeated, in the if(last[c] >= left), last[c] will be greater than -1 (a is 97 in ascii)
        //so the condition accomplishes and you took out that a with left = last[c] + 1, moving a space to the right the left index
        //just as all the sliding window programming nature works. Otherwise, just last[c] = right; willl be executed, updating the both
        //the last aparrition of the repeated or no repeated char. For example, if a appears in right=10, last['a'] = last[97] = 10
        //so if an a appears again  last[c]=last[97]=10 >= left is gonna accomplish, and indicating an a is again inside the window so well have
        //to take it out again with left = last[c] + 1;. If the character is repeated it guarantees last[c] >= left, beacuse if for example
        // we get 5 >= 10 it means we saw a repeated character but its outside the window so no matters. So the 'last' array
        //saves the indexes only for that if to test if (last[c] >= left).
        //So each itearation right advances and if char is repeated left to, this changes the window size, so this indexes just represents
        //the window size. at the end we calculate the max size with max = Math.max(max, right - left + 1);, using +1 due to we start from right=0.
        Arrays.fill(last, -1);//we fill the array with -1 to show every ascii char has no repeated chars
        int max = 0, left = 0;
        for (int right = 0; right < s.length(); right++) {

            //will this work for overlaps like abmbcbga?
            char c = s.charAt(right);
            if (last[c] >= left) {//last[c] will be -1 if the char is not repeated, so it will be -1 < left because least value left can hold is 0
                //if it is repeated, it will be for example 10>=8 so it indicates a repeated char inside the window. last[c] represents the last apparition
                //of character c, so if the condition last[c] >= left it means that the char c already appeared once inside the window, which is different
                //from the actual char c (s[right]). So it is repeated, this is the reason because this comparison works for detecting
                //repeated chars
                left = last[c] + 1; //we move left to take the repeated char out of the window to its last apparition + 1 to exclude it.

            }
            last[c] = right;//we register the actual apparition of the repeated or no repeated char, so well have its last apparition available for later
            max = Math.max(max, right - left + 1);//we calculate if the max size of the window increased
        }
        System.out.println("Max substr non repeating chars: " + max);

    }

    //PATRON DE VENTANA DESLIZANTE: 1.-Crear registro. 2.-Mover indices o posiciones. 3.-Comparar tamaño de la
//    ventana
    //Si no creas el registro no vas a saber hacia a donde mover el puntero left
    //Memorization codifications for longest substring no repeating chars (last algorithm)
    public static void longestSubstringLengthNonRepeatingCharsPractice2(String s) {

        int[] asciiIndexHolder = new int[128];
        int left = 0, max = 0;

        Arrays.fill(asciiIndexHolder, -1);

        for (int right = 0; right < s.length(); right++) {
            char charToAnalize = s.charAt(right);

            if (asciiIndexHolder[charToAnalize] >= left) {
                left = asciiIndexHolder[charToAnalize] + 1;
            }
            asciiIndexHolder[charToAnalize] = right;

            max = Math.max(max, right - left + 1);
        }
        System.out.println("Max lenght: " + max);

    }

    //********************************************************************************************+
    //RACIONALIZACIONES IMPORTANTES

    //3 criteras or parameters has to be met to string algorithms, depending on this the method is used
    //1.-Ask for range: in this case: length/amount/exactly/no more/more than/containing all/repeating or not
    //2.-Of what length: shortest/longest/exactly
    //3.-Type: substring/subsequence

    //La ventana deslizante funciona si es subcadena es contigua y requiere ir
    // avanzando por la derecha y sacando por la izquierda. Un caso donde no funcionaría es: se avanza
    // del centro a los lados
    //(palíndromos), o son caracteres no continuos (subsecuencias), o se tienen que descartar cadenas
    //enteras por la izquierda, porque podría descartarse un overlap sin querer y este sea una solución

    //Puede que para las subsecuencias la fuerza bruta expansiva hacia los lados si funcione

    //La ventana deslizante funciona porque avanza y descarta uno a uno, no hay overlaps saltados. NO funciona
    //si te sacas subcadenas enteras por la izquierda por el overlap.
    //Bruteforce con expansión hacia los lados puede ser util en el caso de avanzar a la izquierda u overlaping

    //*********************************************************************************************

    //Abstract:
    //sliding window with lists as registers, taken out full substrs by left side
    //(is valid since in this case the sliding window checks all cases so no
    //overlaps wasted, because we need non repeating chars substrs
    //RATE: 0/10
    //TRUSTABLE: NO, OMMITS OVERLAPS
    //No. Of lines: 8/10
    //Readiness: 9/10
    //efficacy: 0/10
    //complexity of efficiency O(n)

    public static void longestSubstringLengthNonRepeatingCharsWithMapPractice3(String s) {


        int left = 0, max = 0;
        List<Character> charRegister = new ArrayList<>();
        List<String> prospects = new ArrayList<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (!charRegister.contains(c)) {
                charRegister.add(c);
            } else {

                String prospect = s.substring(left, right);
                prospects.add(prospect);
                charRegister.clear();
                charRegister.add(c);//to avoid losing actual char
                max = Math.max(max, right - left);
                if (right == s.length() - 1)
                    prospects.add(Character.toString(c));//to dont lose last char because of our for loop
                //iteration nature the las char is ommited
                left = right;//adjust window
            }
        }
        List<String> solutions = new ArrayList<>();
        for (String prospect : prospects) {
            if (prospect.length() == max) {
                solutions.add(prospect);
            }
        }
        System.out.println("answers: " + solutions);
        System.out.println("max size" + max);

    }

    //Trustable: YES, O(n)
    public static void fibonacci(int n) {

        if (n <= 1) System.out.println(n);

        BigInteger prev = BigInteger.valueOf(0);
        BigInteger actual = BigInteger.valueOf(1);
        BigInteger next = BigInteger.ZERO;

        System.out.print("0, 1, ");
        for (int i = 2; i < n; i++) {

            next = prev.add(actual);
            prev = actual;
            actual = next;
            System.out.print(next + ", ");
        }
    }

    //*************** LOS SIGUIENTES 3 ALGORITHMS DEMUESTRAN REDUCCIÓN DE COMPLEJIDAD PASO A PASO

    //Abstract: find all anagrams of s2 in s1
    //Efficacy: 100%
    //Time Efficiency: O(n^3) (n^3 instrucciones) (30%, podría ser reducido a n^2 o mejor aún a n)
    //Space Efficiency: O(n^2), el agoritmo solo guarda las que tienen el tamaño del anagrama, si a eso le
    //n, entonces es n^2 espacios, si por ejemplo s1=abcabc...abc, y s2=abc, entonces guardas n cadenas de
    //n tamaños = O(n^2) (cuánta memoria se usa, en este caso caracteres)
    //Pattern: brute force
    //Tested: yes
    //Difficulty: B+
    //Best Version?: For interviews: yes For Optimization: no
    //Example data to test: lisstenassislentlllentssi, ssilent
    //Output: lissten, sislent lentssi
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //read the comments carefully !
    //possibly could be reduced to n^2
    //El break reduce en un orden la complejidad
    //espacial no guardas todas, solo una por for del j o sea n de tamaño 1,
    // si guardas todas como en este caso sin el break son n^2 (muchas sin el break)
    // cadenas de tamaño n == O(n^3)
    public static void findAllAnagramsN3(String s1, String s2) {

        int maxLen = 0;
        List<String> prospects = new ArrayList<>();
        int[] s2Freqs = new int[26];
        Arrays.fill(s2Freqs, 0);
        int[] tFreqs = new int[26];
        Arrays.fill(tFreqs, 0);
        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            s2Freqs[c - 'a']++;
        }

        //FOR TRIANGULAR
        //Por qué este for es n^2 si el for interno se ejecuta menos veces que k?
        //se le llama for triangular
        //por que para n veces el for de la j se ejecuta n+(n-1)+(n-2)+(n-3)+...+1, digamos que n es 5, entonces es
        //5+4+3+2+1, lo cual forma un triangulo (lo visualizamos invertido para mayor facilidad):
        //*
        //**
        //***
        //****
        //*****
        //Eso es una serie algebráica triangular, que converge a:
        //(n(n+1))/2 = O(n^2), nos quedamos con el termino dominante porque es el que crece más rápido
        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j < s1.length(); j++) {
                Arrays.fill(tFreqs, 0);//be careful where you clean the register structure
                boolean anagram = true;//be careful with the 1 or zero logic
                String t = s1.substring(i, j + 1);//substring puede generar O(n), aguas
                for (int k = 0; k < t.length(); k++) {//T(n)=O(n^3)
                    char c = t.charAt(k);
                    tFreqs[c - 'a']++;//be careful if you use mayus, minus or ascii or infinite
                }
                for (int l = 0; l < 26; l++) {//O(c)
                    if (tFreqs[l] != s2Freqs[l]) {
                        anagram = false;
                        break;
                    }
                }
                if (anagram) {
                    prospects.add(t);
                    break;//an outside break or wrong put break could cut your strings wrong and ruin it all
                    //Complejidad de memoria: O(n^2) no O(n^3) ya que el break hace que
                    // guardes solo una por cada for que usa la i como indice, se explica en el siguiente
                    //comentario
                }
            }
        }
        //Complejidad de memoria: O(n^2) no O(n^3) ya que el break hace que guardes solo una por cada
        //for que usa la i como indice, una por cada indice i y cada una de tamaño n
        //Sería n^3 si no pusieses el break y guardara todas, serían de base n^2 que siempre es lo
        // que da la fuerza bruta por una n extra que es el tamaño variable
        //imagina s1: aaaaaaa...aaa, s2=a, se queda en n de tamaño n, en fuerza bruta se añade una n que
        //es la dimesión extra por el tamaño variable
        for (String s : prospects) {
            System.out.println(s);
        }

    }

    //Abstract: same as before but reduced from n^3 to n^2, findAllAnagramsN2
    //Efficacy: 100%
    //Time Efficiency: O(n^2)
    //Space Efficiency: O(n^2*m) = O(n^2) se reduce n porque guardas una por cada iteracion del for con i
    //de tamaño n, entonces = n^2
    //sii m es aprox n sería O(n^3)
    //Pattern: brute force
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: maybe For Optimization: no
    //Example data to test: lisstenassislentlllentssi, ssilent
    //Output: lissten, sislent, lentssi
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //si relenas de uno en uno en vez de cortar toda la cadena
    //y contar todas las frecuencias se reduce a n^2
    //El break reduce en un orden la complejidad
    //espacial ya que en este caso a diferencia del anterior
    // no guardas todas, solo una por for del j o sea n de tamaño 1,
    // si guardas todas sin el break como el caso anterior son n^2 (muchas por no
    // poner break) cadenas de tamaño n == O(n^3)
    public static void findAllAnagramsN2(String s1, String s2) {
        List<String> prospects = new ArrayList<>();
        int[] s2Freqs = new int[26];

        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            s2Freqs[c - 'a']++;
        }

        for (int i = 0; i < s1.length(); i++) {
            int[] currentFreqs = new int[26];
            for (int j = i; j < s1.length(); j++) {
                char c = s1.charAt(j);
                currentFreqs[c - 'a']++;//si relenas de uno en uno en vez de cortar toda la cadena
                //y contar todas las frecuencias se reduce a n^2

                int currentLength = j - i + 1;

                if (currentLength > s2.length()) break;//El break reduce en un orden la complejidad
                //espacial ya que no guardas todas

                if (currentLength == s2.length()) {
                    boolean anagram = true;
                    for (int k = 0; k < 26; k++) {
                        if (currentFreqs[k] != s2Freqs[k]) {
                            anagram = false;
                            break;
                        }
                    }
                    if (anagram)
                        prospects.add(s1.substring(i, j + 1));
                }
            }
        }
        for (String s : prospects)
            System.out.println(s);

    }

    //Abstract: find all s2 anagrams in s1 with n time complexity
    //Efficacy: 100%
    //Time Efficiency: T(n) = O(26*n) == O(n), el 26 por las 26 iteraciones posibles del equals
    //Space Efficiency: S(n) = O(n*m), n cadenas de tamaño m, m es el tamaño de s2, casi siempre O(n)
    //Excepto cuando m == n o sea casos minimos, para efectos prácticos O (n)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: yes For Optimization: yes
    //Example data to test: lisstenassislentlllentssi, ssilent
    //Output: lissten, sislent, lentssi
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:

    //si quitas uno por la izquierda por logica no puede tener el mismo tamaño que
    //==s2 por lo tanto sigues agragando un con el bucle right, y así despues de añadir
    //el nuevo caracter de right volverá a == s2, lo agregas a s2 si no se sigue añadiendo
    //caracter de right a testMap y se repite el proceso cada vez que sea > s2 y no
    //omites overlap
    //esta es la respuesta a la duda que tienes de quitar uno por la izquierda y añadir
    //uno por la derecha, si no añadimos el de right la cadena va a ser < s2 y entonces
    //necesita añadir nuevos caracteres en este caso el de right
    public static void findAllAnagramsN(String s1, String s2) {
        int left = 0;
        List<String> prospects = new ArrayList<>();
        Map<Character, Integer> s2Map = new HashMap<>();
        for (char c : s2.toCharArray()) {
            s2Map.put(c, s2Map.getOrDefault(c, 0) + 1);
        }
        Map<Character, Integer> testMap = new HashMap<>();
        for (int right = 0; right < s1.length(); right++) {
            char c = s1.charAt(right);
            testMap.put(c, testMap.getOrDefault(c, 0) + 1);
            if (right-left+1 > s2.length()) {//in this case as the window size is fixed we use window size
                //agains s2 size
                char l = s1.charAt(left);
                testMap.put(l, testMap.get(l) - 1);
                if (testMap.get(l) == 0) testMap.remove(l);
                left++;
            }
            if(right-left+1==s2.length()){
                if(s2Map.equals(testMap)) {
                    prospects.add(s1.substring(left, right + 1));
                }
            }
        }
        for(String s : prospects)
            System.out.println(s);
    }

    //Abstract: Kadane Algorithm. Given a nums pos/neg array, find the subarray that has the max sum.
    //Efficacy: 10/10
    //Time Efficiency: T(n) = O(n)
    //MEMORY COMPLEXITY SMALL LESSON:
    //Space Efficiency: S(n) = O(n) (con to;do e input), O(c) sin input, pero por convencion se usa
    //la memoria dentro de la subrutina no se considera el input. Si por ejemplo, ya dentro de la subrutina
    //se hace algo como int[] nums2 = int[n]; entonces si sería O(n).
    //Que pasa si? a) long[] array = new long[n] o b) BigInteger[] array = new BigInteger[n];?
    //si no se pide a detalle, no importa el tipo de dato lo sigues dando como n. Si quisiese ponerte
    //quisquilloso y contemplar el tipo de dato, simplemente sería S(n) = O(k*n), donde k son los bytes
    //y que al final del día seguiría siendo O(n).
    //Tested: YES
    //Best Version: COMPLETELY FUNCTIONAL BUT LINES CAN BE REDUCED IN NEXT EXAMPLE, THIS IS MORE
    //SELF EXPLANATORY.
    //Example data to test: int[] nums = {-2,1,-3,4,-1,2,1,-5-4};
    //Documentation Quality: 10/10
    //Trustable: YES
    public static void kadane(int[] nums) {
        int currentSum = 0;//suma actual
        int maxSum = nums[0];//Suma maxima encontrada alguna vez (global)

        int tempStart = 0;//potential correct start
        int start = 0;//definitive correct start
        int end = 0;//definitive correct end

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > currentSum + nums[i]) {//si por ejemplo, 3 > -5 + 1 (falso,
                //currentSum+nums[i] es expresion que da un entero negativo), entonces nos deshacemos
                //de toda la suma pasada, ya que una suma negativa nunca incrementa y eso buscamos
                currentSum = nums[i];//reiniciamos currentsum aquí ya que al recortar este es el primer valor
                tempStart = i;//Se actualiza con este posible mejor inicio, pero podría no ser el mejor
                //por eso el definitivo se define en *)
            } else {
                currentSum = currentSum + nums[i];//si la suma currentSum + nums[i] no es mejor que nums[i]
                //segumimos acumulando
            }

            //Solo si la suma actual del bucle actual es mejor que la maxSum (global)
            if (currentSum > maxSum) {
                maxSum = currentSum;//Actaulizamos la maxima global
                start = tempStart;//*), start se queda ya en tempstart que ya no es potencial si no el start
                //de la suma global maxima por eso estamos en este if
                //recuerda que start es el de más a la izquierda
                end = i;//el indice final del mayor subarreglo, el de más a la derecha
            }

        }
        //Si int[] nums = {-2,1,-3,4,-1,2,1,-5-4};
        //maxSum=6
        //start=3
        //end=6
        System.out.println("Max Sum: " + maxSum);
        System.out.println("start: " + start);
        System.out.println("end: " + end);
    }

    //Abstract: Same than before but lines reduced using Math.max
    //Efficacy: 10/10
    //Time Efficiency: T(n) = O(n)
    //Space Efficiency: T(n) = O(c)
    //Tested: YES
    //Best Version?: REDUCED, BUT LESS ROBUST, BEST FOR INTERVIEW
    //Example data to test: int[] nums = {-2,1,-3,4,-1,2,1,-5-4};
    //Documentation Quality: 10/10
    //Trustable: YES
    public static void kadaneReduced(int[] nums) {

        int max = nums[0];//Aqui inicializamos estas dos variables por ser los dos primeros datos que tenemos
        int currentSum = nums[0];

        for (int i = 0; i < nums.length; i++) {
            //En esta linea vamos sumando currentSum + nums[i] y comparandola con nums[i]
            //si currentSum + nums[i] es menor que  nums[i] la descartamos no nos sirve algo que no añade
            //esta linea es basicamente el if else de arriba
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            //Como current sum siemore considera todos los valores del arreglo, el max siempre termina
            //con el mejor valor del subarreglo, ojo no guarda indices.
            max = Math.max(max, currentSum);
        }
        System.out.println("Max" + max);
    }

    //ALGORITMO INCORRECTO; PIERDES SUBSTRINGS A LA IZQUIERDA DE RIGHT, VENTANA DESLIZANTE NO SIRVE
    //PARA LISTAR CADENAS SOLO PARA ENCONTRAR UNA QUE TENGA UN CRITERIO COMO LA MAS LARGA SIN CARACTERES
    //REPETIDOS
    //DESCARTAR
    public static void longestSubstringLengthNonRepeatingCharsANDLISTINGSTRINGSPractice1(String s) {

        //TIP***********+
        //Recuerda que otra herramienta muy importante siempre ha sido poner ejemplos de salida, así
        //adaptas el algoritmo
        //a
        //aa
        //abba
        //abbba
        //abcann
        //aobgjbbbwwwwggowal //a repeated is not valid, is subsequence and those probably needs dp or other method
        //aaaa
        //aaaaa
        //avba
        int left = 0, max = 0;
        List<Character> register = new ArrayList<>();
        List<String> prospectAnswers = new ArrayList<>();
        for (int right = 0; right < s.length(); right++) {
            char charToTest = s.charAt(right);

            if (!register.contains(charToTest)) {
                register.add(charToTest);
                String prospectString = s.substring(left, right + 1);
                prospectAnswers.add(prospectString);
                max = Math.max(max, right - left + 1);
            } else {
                while (s.charAt(left) != charToTest) left++;
                if (s.charAt(left + 1) == s.charAt(right)) {
                    prospectAnswers.add(String.valueOf(charToTest));
                    prospectAnswers.add(String.valueOf(charToTest));
                    left++;
                    register.clear();
                } else {
                    register.remove(Character.valueOf(charToTest));
                    left++;
                    right--;
                }
            }
            if (right == s.length() - 1) {
                prospectAnswers.add(String.valueOf(s.charAt(right)));
            }
        }
    }

    //*************CORRECT ANSWER longest substring non repeating characters and listing strings
    //Qualifications
    //Efficacy: 10/10
    //efficiency: 10/10
    //Complexity; O(n2) (cannot reduce it, listing all substrings is at least n2)
    //Made by: IA
    //Technique: Double for truncated by left (simulates sliding window no omitting overlaps)

    //this will print all non-repeating chars substrings of all sizes, even the longest ones
    //a more complete version is implemented in next algorithm
    public static void longestSubstringLengthNonRepeatingCharsANDLISTINGSTRINGSPractice2(String s) {

        for (int i = 0; i < s.length(); i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < s.length(); j++) {

                if (seen.contains(s.charAt(j))) break;

                seen.add(s.charAt(j));
                System.out.println(s.substring(i, j + 1));
            }
        }
    }

    //Absract: Same as before but with all functionalities, 9 code lines.
    public static void longestSubstringNoRepeatingCharsOfficialMethod(String s) {

        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                if (seen.contains(s.charAt(j))) break;
                seen.add(s.charAt(j));
                String actual = s.substring(i, j + 1);
                System.out.println(actual);
                if (actual.length() > max) max = actual.length();
            }
        }
    }

    //Abstract:
    //List ALLL the possible substrings of  string. As substrings has continuous indexes,
    //we list from the first second until the end, the from the second char until the end, and so.
    //Qualifications:
    //Efficacy: 10/10
    //Efficiency: 10/10
    //Understandability: 10/10
    //Time Complexity: O(n2)
    //Made by: Me
    public static void listAllSubStringsIncludingAllCharacters(String s) {

        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                System.out.println(s.substring(i, j + 1));
            }
        }
    }


    //anagrams
    //s = "listen", t = "silent" → true

    //s = "rat", t = "car" → false

    //Qualifications:
    //Efficacy: ?/10
    //Efficiency: ?/10
    //Understandability: 6/10
    //Trustable: NO
    //Time Complexity: O(n2)
    //Made by: IA
    public static boolean anagram(String s, String t) {
        if (s.length() != t.length()) return false;//you cannot compare "abbcd" and "abba", leghts distinct not anagrams
        Map<Character, Integer> map = new HashMap<>();
        //count characters in s
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);//Map.put adds just one netry for a + b but adds V for each appeearence because the +1
        }

        for (char c : t.toCharArray()) {

            if (!map.containsKey(c)) {//esto asegura que el char de s si existe en t para procesarla en la siguiente linea
                //si la letra no existe (porque el anagrama debe tener la mismas letras)
                return false;//ai no lo contiene no es anagrama ademas sirve en la siguiente linea
            }
            map.put(c, map.getOrDefault(c, 0) - 1);//map.getOrDefault(c, 0) - 1 para que con un caracter en t que no exista en s no cause NullPointerException
            //el for da vueltas la misma cantidad de letras que t tenga, aunque el mapa solo tenga a y b, por eso quita varias veces
            //map.put(c, map.getOrDefault(c, 0) - 1); por ejemplo una c en abbaa y abbca, map.getOrDefault(c, 0) -1 regresa -1 y falla en la
            //siguiente instruccion ya que c será -1, negativo entonces no es anagrama
            if (map.get(c) < 0) {
                return false;
            }
        }
        //si ha dejado las letras en el mapa en 0 todas, por ejemplo abba y aabb dejará en el ultimo for {a=2} y b={2}, como la segunda
        //cadena tiene 4 letras itera  cuantro veces. Como son las mismas se resta parejo en a y b del mapa, y quedan en 0 a y b, esa
        //es la condición para que se cumpla un anagrama (al iterar 4 vees en el mapa con a=2 y b=2 se restan parejo por que map.getOrDefault(c, 0) - 1
        //en el segundo bucle las encuentra parejo las 4 veces y los deja en 0
        return true; //anagram ok;
    }


    //Abstract: Same algorithm than before but easier to read
    //Qualifications: 10/10, O(n)
    public static void anagramCorrect(String s1, String s2) {

        Map<Character, Integer> f1 = new HashMap<>();
        Map<Character, Integer> f2 = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            f1.put(s1.charAt(i), f1.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            f2.put(s2.charAt(i), f2.getOrDefault(c, 0) + 1);
        }
        System.out.println(f1.equals(f2));
    }

    public static boolean simplePalindrome(String prospect) {
        int left = 0;
        int right = prospect.length() - 1;
        while (left < right) {
            if (prospect.charAt(left) != prospect.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

//    Problema: Revertir palabras en una oración
//
//    Ejemplo:
//
//    Input: "the sky is blue"
//
//    Output: "blue is sky the"
//
//    Reglas:
//
//    Solo se invierten las palabras, no los caracteres dentro de cada palabra.
//
//    Ignora espacios extra al principio o al final.
//
//    Mantén solo un espacio entre palabras.

    public String reverseWordsInOration(String disorderedWords) {

        String[] orderedWords = disorderedWords.trim().split("\\s+"); //regex to treat as many spaces as 1
        StringBuilder reversedWords = new StringBuilder();
        for (int index = orderedWords.length - 1; index >= 0; index--) {
            reversedWords.append(orderedWords[index]);
            if (index != 0) reversedWords.append(" ");//añadir espacios entre palabras excepto al final
        }
        return reversedWords.toString();

    }

    public static void reverseWordsInOrationPractice1(String text) {

        String[] words = text.trim().split("\\s+");
        StringBuilder reversedWords = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {

            reversedWords.append(words[i]);
            reversedWords.append(" ");

        }
        System.out.println(reversedWords.toString());
    }

    //Abstract: Find the biggest palindrome in s1
    //This is made by bruteforce which increases time complexity but reduces
    //understandability complexity a lot. Best way to implement it.
    //QUALIFICATIONS:
    //Understandability: 10/10
    //Efficacy: 10/10
    //Efficiency:
    //Time: T(n) = OMEGA(n^3), THETA(n^3), O(n^3).
    //Space: S(n) = O(n)
    //Tested: YES
    //Made by: MEMORY
    public static void biggestPalindromeInS1(String s1) {

        String res = "";

        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j < s1.length(); j++) {
                String sub = s1.substring(i, j + 1);
                if (isPalindrome(sub) && sub.length() > res.length()) {
                    res = sub;
                }
            }
        }
        System.out.println("Res: " + res);

    }

    public static boolean isPalindrome(String prospect) {

        int left = 0, right = prospect.length() - 1;
        while (left < right) {
            if (prospect.charAt(left) != prospect.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }


    //Qualifications:
    //Efficacy: ?/10
    //Efficiency: ?/10
    //Understandability: 3/10
    //Time Complexity: O(n2)
    //Made by: Me
    public static void longestSubStringLengthNonRepeatingCharsBruteForce(String s) {


        //wwwwpoiuyjhaaaaaaaaaa
        int counter = 0, accumulator = 0;
        String biggestNonRepeatingString = "";
        for (int index = 0; index < s.length() - 1; index++) {
            List<Character> charRegister = new ArrayList<>();
            int left = index, right = index + 1;
            boolean repeated = false;
            counter = 0;
            while (left >= 0 && right < s.length() - 1 && repeated != true) {

                char leftChar = s.charAt(left), rightChar = s.charAt(right);
                if (charRegister.contains(s.charAt(left)) || charRegister.contains(s.charAt(right))
                        || (s.charAt(left) == s.charAt(right))) {

                    if (counter > accumulator) {//why to do this? just discard with repeated = true and go for the next for cycle
                        biggestNonRepeatingString = s.substring(left + 1, right);
                        accumulator = counter;
                    }
                    repeated = true;
                } else {

                    charRegister.add(s.charAt(left));
                    charRegister.add(s.charAt(right));
                    counter = counter + 2;
                    left--;
                    right++;
                }
            }
        }
        System.out.println("Longest sub str non rep chars: " + biggestNonRepeatingString + ". Size: " + accumulator);

    }


    //*******CORRECT ANSWER FOR ANAGRAMS
    //Abstract: El algoritmo previo estaba mal, tenía complejidad innecesaria (T(n)=O(n^2)), cuando
    //fácilmente podría hacerse como este que es O(n). Solo debes de llenar un mapa para cada
    //string y comparar ambos mapas al final. los mapas son iguales sii tienen las mismas llaves y
    //mismos valores para cada llave

    //Qualifications:
    //Efficacy: 10/10
    //Efficiency: 10/10
    //T(n) = OMEGA(n), THETA(n), O(n)
    //T(s) = O(n), two maps which size is dependent of n
    //Understandability: 10/10
    //Trustable: YES
    //Made by: FULL ME

    public static void anagramBruteForceReadinessImproved(String s1, String s2) {

        if (s1.length() != s2.length()) {
            System.out.println("Error: Different string sizes");
            return;
        }
        Map<Character, Integer> s1Register = new HashMap<>();
        Map<Character, Integer> s2Register = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {

            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            s1Register.put(c1, s1Register.getOrDefault(c1, 0) + 1);
            s2Register.put(c2, s2Register.getOrDefault(c2, 0) + 1);
        }

        if (s1Register.equals(s2Register)) {
            System.out.println("Anagrams.");
        } else System.out.println("Not anagrams");

    }


    //SUBCADENA VS SUBSECUENCIA ************************************************************************

    //REVISED RATIONALIZATION: YES

    //LA SUBSECUENCIA SIEMPRE ES CONTINUA EN INDICES, EN ADOBECODEBANC, BANC ES SUBCADENA.
    //SI PIDEN BUSCAR SUBCADENA QUE CONTENGA UN CONJUNTO DE CHARS, POR EJEMPLO ABC, BANC ES UNA SUBCADENA
    //SOLUCIÓN, AUNQUE TENGO BASURA INTERMEDIA (LA N), LOS INDICES SON CONTINUOS Y ES LA CONDICIÓN DE SUBCADENA.
    //LA SUBSECUENCIA EXIJE SALTARSE INDICES. ONC, POR EJEMPLO, SE SALTA INDICES. NO HAY CRITERIO DE BUSQUEDA
    //AQUI. SIN EMBARGO, EN OTRO CASO, SI EL CRITERIO DE BUSQUEDA FUERA ONC, ENTONCES UNA SUBCADENA VALIDA
    //SERÍA ODEBANC.

    //EN RESUMEN, LA SUBCADENA SIEMPRE ES CONTINUA EN INDICES AUNQUE TENGA BASURA INTERMEDIA
    //LA SUBSECUENCIA SE SALTA INDICES

    //LA SOLUCIÓN ESTÁ EN SI LOS INDICES SON CONTINUOS O NO


    // !!!!!!!! THIS ALGORITHM IS INCORRECT. HERE, THE STRING IN THE WINDOW IS COMPARING EXACT STRINGS
    //HOWEVER, IF THE TARGET IS ABC AND YOU HAVE ADOBECODEBANC, ABC != BANC BUT BANC IS A SOLUTION AND WILL
    //BE DISCARDED BECAUSE YOURE COMPARING ABC AGAINS BANC. YOU NEED HASHMAP FOR FRECUENCIES AND IGNORING
    //INTERMEDIATE GARBAGE
    public static void shortesSubstringContainingAllChars(String s1, String s2) {


//    s = "ADOBECODEBANC"
//    t = "ABC"

    /*
    1.-recorre letra por letra la primera cadena del centro a los lados
    2.-dentro del while, siempre comprueba si la nueva subcasena tiene todps
    los caracteres de s2, si si guardala en un list
    3.-Devuelve la mas corta de ese list
     */

        //"abcaxdeftcsaxca","cax"
        List<String> validStrings = new ArrayList<>();
        for (int index = 0; index <= s1.length() - 1; index++) {

            boolean stringFound = false, endsReached = false;
            int left = index, right = index;
            if (s1.length() == 1) return;
            while (!stringFound && endsReached != true) {
                String actualSubstr = s1.substring(left, right + 1);
                if (containsAllChars(actualSubstr, s2)) {
                    validStrings.add(actualSubstr);
                    stringFound = true;
                } else {
                    left--;
                    right++;
                    if (left < 0 || right > s1.length() - 1) endsReached = true;
                }
            }

        }
        String answerProspect = s1;
        for (String subStr : validStrings) {
            if (subStr.length() < answerProspect.length()) answerProspect = subStr;
        }
        System.out.println("++++++++++++Answer: " + answerProspect);


    }

    //This is another way to check it
    public static boolean containsAllChars(String s1, String s2) {

        for (char c : s2.toCharArray()) {
            if (s1.indexOf(c) == -1) return false;
        }
        return true;
    }

    //THIS IS ALSO INCORRECT. AGAINS COMPARING DIRECT STRINGS
    //BRUTE FORCE nuestra tecnica comun de expansion del centro a los lados, si embargo se puede hacer con
    //ventana deslizante considerando todas las cadenas, lo haremos en el proximo ejemplo
    public static void shortestSubstringContainingAllCharsPractice1V1(String s1, String s2) {

        int left = 0, right = 0;
        List<String> stringProspects = new ArrayList<>();
        while (right < s1.length()) {

            String s = s1.substring(left, right + 1);
            if (stringContainsAllChars(s, s2)) {

                stringProspects.add(s);
                right++;
                left = right;
            } else {
                right++;
                left--;
                if (left < 0) {
                    left++;
                }
            }
        }

    }

    //si una operacion es particularmente dificil modularizala al maximo
    public static boolean stringContainsAllChars(String s1, String s2) {

        if (s1 == null || s2 == null) return false;
        for (char c : s2.toCharArray())
            if (s1.indexOf(c) == -1) return false;
        return true;
    }


    //************ CORRECT ANSWER
    //Abstract: Descriptive in name, shortest substring in s1 containing al s2 chars
    //Qualifications
    //Efficacy: 10/10
    //Eficiency: 10/10
    //Complexity: O(k*n)
    //Trustable: YES
    //Made by: ME
    //NOTAS: VICTORIA!!! El algoritmo fue hecho sin ayuda de IA, probado con total exito y ante toda la desven-
    //taja que tengo contra la IA mi solucion fu mas legible, mas depurable, más robusta y funcional, mantenienedo
    //basicamente la misma complejidad, O(kn), ya que ningun bucle interno se repite las n veces que el externo
    //(REGLA DE LA REGLA U OPTIMIZACIÓN AMORTIZADA)
    //Fue hecho en 1 hora exacta y el funcionamiento es nuevo!
    //Tambien lista todas las posibles substrings validas sin ser O(n^2)

    public static void shortestSubstringContainingAllCharsPractice2(String s1, String s2) {


        int left = 0, min = s1.length();
        List<String> propsectAnswers = new ArrayList<>();
        Map<Character, Integer> s2Register = new HashMap<>();
        Map<Character, Integer> testRegister = new HashMap<>();

        for (char c : s2.toCharArray())
            s2Register.put(c, s2Register.getOrDefault(c, 0) + 1);

        for (int right = 0; right < s1.length(); right++) {

            char actualChar = s1.charAt(right);
            testRegister.put(actualChar, testRegister.getOrDefault(actualChar, 0) + 1);
            int state = compareMaps(testRegister, s2Register);
            switch (state) {//case 1: map1<map2. case 2: map2>map1. Case 3 map1==map2
                case 1:
                    continue;
                case 2:
                    testRegister.put(actualChar, testRegister.get(actualChar) - 1);
                    left++;
                    right--;
                    break;
                case 3:
                    //delete left possible unwanted chars
                    //while testRegister.charAt(left) != a | b | c
                    //Because, for example, you could get a string like this NMABDC, you'll need to remove NM
                    while (!s2Register.containsKey(s1.charAt(left))) left++;
                    String prospectAnswer = s1.substring(left, right + 1);
                    //String prospectAnswer = rawProspectAnswer.replaceFirst("^[^"+s2+"]+", "");
                    min = Math.min(min, right - left + 1);

                    propsectAnswers.add(prospectAnswer);
                    testRegister.put(s1.charAt(left), testRegister.get(s1.charAt(left)) - 1);
                    if (testRegister.get(s1.charAt(left)) == 0) testRegister.remove(s1.charAt(left));
                    left++;
                    //right--; //not need, incrementing left changes completely the string so we need the next
                    //loop to verify if its correct
                    break;
                default:
                    throw new IllegalStateException();

            }

        }
        List<String> answers = new ArrayList<>();
        for (String prototype : propsectAnswers)
            if (prototype.length() == min)
                answers.add(prototype);

        System.out.println("Accomplishing strings: " + propsectAnswers);
        System.out.println("Min: " + min);
        System.out.println("Final Shortest Answers: " + answers);

    }

    public static int compareMaps(Map<Character, Integer> map1, Map<Character, Integer> map2) {

        //case 1: map1<map2. case 2: map2>map1. Case 3 map1==map2
        int state = 0;
        for (var tuple : map2.entrySet()) {
            //case 1;

            if (!map1.containsKey(tuple.getKey()) || map1.get(tuple.getKey()) < tuple.getValue()) {
                state = 1;
                return state;
            }
            //case 2;
            else if (map1.get(tuple.getKey()) > tuple.getValue()) {
                state = 2;
                return state;
            }
        }
        state = 3;
        return state;
    }


    //*********************** CLASS: IMPORTANT: SUBSTRING VS SUBSEQUENCE ********************************************
    //Abstract: Remake 3, due that the two previous versions were wrong
    //Giving string s=ADOBECODEBANC
    //and string t=ABC
    //IMPORTANT !
    //A valid substring for s is "BANC", because letter indexes are continuous, thats the definition of
    //substring.
    //A valid subsequence for s is "ADOBEC" due that subsequence has jumps between the chars INDEXES. Thats the
    //definition of subsequence. But this is also a substring, due that is in order.
    //"CEDA" has no order, no order means no subsequence neither substring
    //Formally, all substrings are subsequences but not all subsequences are substrings
    //(BANC has order and its continous so its both, but ADOBEC has jumps so is subsequence but no substring).
    //More easily, if it has jumps between INDEXES NO CONTENT it is a subsequence, if not substring.
    //In set theory, substring set is a subset of subsequence set.


    //Algorithm to compue all the substrings in s1 that has all the chars of s2
    //It is made with maps, no sliding window.
    //s2 can contain repeated characters, then get the min size and all strings that has that size
    //it basically adds each char to a map, the when the map has all the s2 chars converts it to string
    //and saves it to a list of answers, then the map is clear and continues saving until the end finding
    //all the valid string to the right but losing all left chars when the map is cleared, so
    //the lose overlap strings is a problem isn't still solved.

    //**********************************************************************************************


    //Qualifications:
    //Efficacy: ?/10
    //Efficiency: ?/10
    //Understandability: 7/10
    //Time Complexity: O(n2)
    //Made by: Me
    //Tested: NO
    //Trustable: NO
    public static void shortesSubstringContainingAllCharsPractice3(String s1, String s2) {

        int min = 0;
        //a map that saves each char of s2 and its frequency
        Map<Character, Integer> s2CharFrequencyRegister = new HashMap<>();
        //map to save with for each new char appeared by the right
        Map<Character, Integer> rawStringRegister = new HashMap<>();
        //prospects of answer strings
        List<String> prospectToAnswerStrings = new ArrayList<>();

        //fill the map of frequencies of s2
        for (char c : s2.toCharArray())
            s2CharFrequencyRegister.put(c, s2CharFrequencyRegister.getOrDefault(c, 0) + 1);

        //start looping the s1 (main string)
        for (int right = 0; right < s1.length(); right++) {
            char actualChar = s1.charAt(right);
            //fill the register with each appearence of each char
            rawStringRegister.put(actualChar,
                    rawStringRegister.getOrDefault(actualChar, 0) + 1);
            //if that register already contains all the s2 needed frequencies
            if (superMapContainsSubMap(rawStringRegister, s2CharFrequencyRegister)) {

                //convert rawStringRegister to readable string so we can operate over it
                StringBuilder readableStringBuilder = new StringBuilder();
                rawStringRegister.forEach((c, n) -> readableStringBuilder
                        .append(String.valueOf(c).repeat(n)));

                String readableSimpleString = readableStringBuilder.toString();

                //Trim left side with regex (powerful saves loops)


                //***************** REGEX MINI CLASS *************************************************

                //Ejemplo: s1="ADOBECODEBANC", s2="ODE", s3="ODEBANC"
                //String trimmedString = readableSimpleString.replaceFirst( "^[^"+s2+"]+", "");
                //quiere decir, reemplaza al principio ^ (indica al principio donde buscar)
                //cualquiera de la cadena menos ^ODE
                //+ conserva todos los demas
                //

                //Simbolos de regex
                //^[], ^ está al inicio de los corchetes (conjunto de caracteres o clase), idica match al principio
                //de la cadena, concatenado de lo que sigue
                //A$ solo hace match si hay una A al final. $ es el ancla final, indica match al final de la cade
                //HELLO
                //^   $

                //Símbolos:
                //. cualquier char
                //^ inicio de la cadena
                //$ fin de la cadena
                //* 0 o más
                //+ 1 o más
                //? 0 o 1
                //{} repetición exacta/rango
                //() Grupo/captura
                //[] clase de chars
                //` `
                // \ escape
                //\\d+ uno o mas digitos

                //Símbolos especiales (TIENEN QUE SER DENTRO DE UNA CLASE), si los quieres usar como literales
                //se les pone escape, ejemplo, para ] sería \]
                //Solo tienen significado especial (no literal) dentro de una clase si
                //^ cuando está al inicio
                //- cuando está en medio
                //] siempre
                //\ siempre


                //Dentro de [] NO se le necesita poner escape a:
                //. * + ? {} () |
                //si quieres usarlos como regex, van fuera de la clase []
                //Porque son literales directamente

                //Fuera de la clase [] casi TO.DO es especial

                //que hay de .replace? y .replaceAll?
                //->replaceFirst: reemplaza la primera coincidencia del patrón solamente
                //Ejemplo: s1="ADOBEC", s2="OB", s1.replaceFirst("^[^"+s2+"]",""), r="OBEC".
                //->replace:
                //todas las coincidencias. Ejemplo s="a.b.c", s.replace(".", "") = "abc", porque toma . como literal
                //->replaceAll: poderoso, simplemente reemplaza toda la cadena
                //Ejemplo s="a.b.c", s.replaceAll(".", "") = ""

                //trim left side until find a valid char so it can contain garbage
                //left is not needed to cut as it will check any iteration of the for if the register
                //already contains the needed string
                String trimmedString = readableSimpleString.replaceFirst("^[^" + s2 + "]+", "");
                //recalculate the new possible min
                min = Math.min(min, trimmedString.length());
                //clear the new string register so it can save new chars
                rawStringRegister.clear();
                //add the trimmed string to prospects
                prospectToAnswerStrings.add(trimmedString);
            }

        }

        //Print results, include min size and all string coincidences
        int counter = 0;
        List<String> finalAnswers = new ArrayList<>();
        for (String prospectAnswer : prospectToAnswerStrings) {
            counter = prospectAnswer.length();
            if (counter == min)
                finalAnswers.add(prospectAnswer);
        }
        System.out.println("Min length" + min);
        System.out.println("Answers: " + finalAnswers);
    }

    public static boolean superMapContainsSubMap(Map<Character, Integer> superMap, Map<Character, Integer> subMap) {

        //entry set devuelve un set con las tuplas del mapa, se guarda el map en var que es variable generica
        //var infiere el tipo
        for (var tuple : subMap.entrySet()) {
            if (!superMap.containsKey(tuple.getKey()) ||
                    !superMap.get(tuple.getKey()).equals(tuple.getValue()))
                return false;
        }
        return true;
    }

    //CORRECTION OF PREVIOUS ALGORITHM *********************************
    //Abstract:
    //SLIDING WINDOW CORRECT OPERATION (SLIDING WINDOW IS GOOD FOR OPTIMIZATION NO FOR TECHNICAL INTERVIEW
    //SO GO GOR BRUTEFORCE VERSIONS)
    //this version was made, appart from practicing, to correct the previous algorithm which had a
    //misconception about the sliding window operation, we were cutting full chunks of characters of
    // the string s1 string believing left pointer can do this after moving all of that chunk chracters
    //to the right. In the case of sliding window applied to map frequencies,
    // the practical action of this was clearing the actualCharRegister.
    // But this is incorrect for a simple reason, if you delete full chunks of string by the left you lose
    //imoortant characters at the left side that can complete overlap strings. Losing overlap strings
    //is a serious problem, as you lose answer strings. to solve this, we need to understand the
    //correct operation of sliding window method, which is removing only one left char at the time
    //in the case of frequencies, this means to reduce the actualCharRegister in one char, the first
    //that appears in the finalProspectString. This is the behaviour of this algorithm.

    //IMPORTANT FINAL NOTES ****************
    // we discover that the map has to exactly contain what is inside left and right pointers.
    //To solve this kind of problems, (to see if a set has a subset even with other non important chars)
    //you use, a for to naturally add to map register, a comparation function that returns 1 if maps
    //are equal, 2 if map1<map2, 3 if map1>map2, the use a switch to operate depending upon the situation
    //case 1: trim and add to answers list, case 2: continue; (to keep adding chars until theyre equals)
    //case 3: remove the letter that left pointer has from mao, left++, right-- (right-- to avoid do a
    //double jump and jump a char unwantedly

    //Qualifications: ***********
    //Eficacy: 100%
    //Eficiency: O(n2) (Great!)
    //Readiness and understandability: 95%

    public static void longestSubStrContainingAllS2Chars(String s1, String s2) {

        int max = 0;
        int left = 0;
        Map<Character, Integer> s2CharFrequencies = new HashMap<>();
        Map<Character, Integer> actualCharFrequenciesRegister = new HashMap<>();
        List<String> prospectStrings = new ArrayList<>();
        for (char c : s2.toCharArray())
            s2CharFrequencies.put(c, s2CharFrequencies.getOrDefault(c, 0) + 1);
        String prospectAnswer = "";
        for (int right = 0; right < s1.length(); right++) {

            char actualChar = s1.charAt(right);
            actualCharFrequenciesRegister.put(actualChar,
                    actualCharFrequenciesRegister.getOrDefault(actualChar, 0) + 1);
            int mapsState = compareFrequencyMaps(//1=map1=map2, 2=map1<map2, 3=map1>map3
                    actualCharFrequenciesRegister, s2CharFrequencies);
            switch (mapsState) {
                case 1:
                    prospectAnswer = s1.substring(left, right + 1);//must create the prospect string
                    //cutting based on the pointers, not the map content due that map content has no order
                    //if your prospect string is bca which has to contain abc, bca yes it contains abc
                    //so if you proceed to recreate the valid string based on map, it has abc so your prospect
                    //answer is going to be abc, not bca which is the real answer based on the original s1
                    //and left && right pointers.
                    max = Math.max(max, prospectAnswer.length());
                    String trimmedAnswer = prospectAnswer.replaceFirst("^[^" + s2 + "]+", "");
                    prospectStrings.add(trimmedAnswer);
                    break;
                case 2:
                    continue;
                case 3:
                    String tmpString = s1.substring(left, right + 1);
                    char charToRemove = tmpString.charAt(0);
//                    actualCharFrequenciesRegister.put(charToRest, actualCharFrequenciesRegister.get(charToRest)-1);
                    actualCharFrequenciesRegister.remove(charToRemove);
                    left++;
                    right--;

                    //******** REMOVED CODE BUT LEFT FOR FUTURE REFERENCES AND HELP
//                String readableSubString = "";
//                String leftTrimmedSubString = "";
//                StringBuilder readableRawValidSubString = new StringBuilder();
//                actualCharFrequenciesRegister.forEach((key, value) ->
//                        readableRawValidSubString.append(String.valueOf(key).repeat(value)));
//                readableSubString = readableRawValidSubString.toString();
//                leftTrimmedSubString = readableSubString.replaceFirst("^[^" + s2 + "]+", "");
//                max = Math.max(max, prospectAnswer.length());
//                prospectStrings.add(prospectAnswer);
//                while(validSubString && right <= s1.length()-1){
//                    right++;
//                    actualCharFrequenciesRegister.put(s1.charAt(right),
//                            actualCharFrequenciesRegister.getOrDefault(s1.charAt(right), 0)+1);
//                    validSubString = testIfactualCharFrequenciesRegisterHasS2Frequencies(
//                            actualCharFrequenciesRegister, s2CharFrequencies);
//                    //if(!validSubString) right--;//not needed
//                }
//                right--;//for the next loop to avoid lose the evaluation of the actual char
                    //because of right will increase in 1
//                left++;//the substring not valid, move left to right in 1
//                char charToRest = prospectAnswer.charAt(0);
                    //Move left pointer to right, in this case are maps so rest 1 to the first character
                    //of the final valid string
//                actualCharFrequenciesRegister.put(charToRest, actualCharFrequenciesRegister.get(charToRest)-1);
            }

        }

        List<String> finalStringAnswers = new ArrayList<>();
        for (String answerHolder : prospectStrings) {
            if (answerHolder.length() == max)
                finalStringAnswers.add(answerHolder);
        }
        //Remove repeated
        Map<String, Integer> repeatedAnswersRegister = new HashMap<>();
        for (int index = 0; index < finalStringAnswers.size(); index++)
            repeatedAnswersRegister.put(finalStringAnswers.get(index),
                    repeatedAnswersRegister.getOrDefault(finalStringAnswers.get(index), 0) + 1);

//        Error! you're removing all repeated ones, not even leaving one.
//        for(var tuple : repeatedAnswersRegister.entrySet()){
//            for(int counter=0;counter<tuple.getValue()-1;counter++)
//                finalStringAnswers.remove(tuple.getKey());
//        }

        //Correction:
        for (var tuple : repeatedAnswersRegister.entrySet()) {
            for (int index = 0; index < tuple.getValue() - 1; index++) {

                //You should at least leave one of the repeated ones
                repeatedAnswersRegister.put(tuple.getKey(), tuple.getValue() - 1);
            }
        }

        System.out.println("Max size: " + max);
        System.out.println("Answers: " + repeatedAnswersRegister);

    }

    //NOT documented
    public static int compareFrequencyMaps(
            Map<Character, Integer> actualRegister, Map<Character, Integer> s2Register) {

        int state = -1;//1=map1=map2, 2=map1<map2, 3=map1>map3
        boolean validSubString = false;
        //case has not key (map1<map2)
        for (var tuple : s2Register.entrySet()) {
            if (!actualRegister.containsKey(tuple.getKey())) {
                state = 2;
                return state;
            }
        }
        //has all keys but at least 1 value of map 1 is less that the same value for the same key in map 2
        for (var tuple : s2Register.entrySet()) {
            if (actualRegister.get(tuple.getKey()) < tuple.getValue()) {
                state = 2;
                return state;
            }
        }

        //has all keys but at least 1 value of map 1 is bigger than the same value for the same key in map 2
        for (var tuple : s2Register.entrySet()) {
            if (actualRegister.get(tuple.getKey()) > tuple.getValue()) {
                state = 3;
                return state;
            }
        }

        //map1==map2
        state = 1;
        return state;

    }

    //S1 CONTAINS S2 *************************************************************************************
    //Abstract:
    // PRESENCIA: la subcadena más larga en s1 que contenga todos los caracteres en s2 al menos una vez en s1
    //(presencia)
    //TODOS vs EXACTAMENTE : TODOS: son todos más basura. EXACTAMENTE: es exactamente s2
    //ESTE ALGORITMO ES RESULETO POR FUERZA BRUTA
    //Presencia vs Repetición:

    //este problema es ambiguo porque, puede referirse a 3 cosas:

    //1: SOLO PRESENCIA (AL MENOS una de cu o "actual" con letras >= a las de s2): No importa la
    // cantidad de letras que haya en la subcadena a probar de s1 (solo se requiere
    //presencia), por lo que si actual="AABBBCC" y s2="ABC", entonces actual es VALIDA, pues en actual
    //existe presencia de al menos cada una de s2. Esto incluye cadenas con BASURA en actual
    // cono ABKKC, es valida. (if(freq[c] == 0) return false;)

    //2: PRESENCIA CON CANTIDAD: Es decir, deben existir en la cadena a probar la misma cantidad de letras
    //que en s2 + probable basura: es decir si s2="AABCCD" y "actual"=AABHHCCD, actual es válida.

    //3: EXACTAMENTE o ANAGRAMA: Se refiere a estrictamente que en actual existan exactamente las letras de s2 es decir
    //si actual="ABC" y s2="AABBCC", actual sería incorrecta, pero si actual="AABBCC" entonces
    //actual es correcta.
    //En resumen, existen 3 CASOS, 1:PRESENCIA (== 0), 2: PRESENCIA MÁS CANTIDAD (<), 3: EXACTAMENTE
    //IGUAL O ANAGRAMA ( != )
    //Por default asume PRESENCIA MÁS CANTIDAD (<), es lo más seguro que quiera el entrevistador.

    // Qualifications
    //Efficacy:10/10
    //Efficiency = T(n) = O(n^3)
    //Made by: ME
    //Trustable: YES
    //Tested: YES
    public static void longestSubstrLenghtContainingAllS2CharsPRESENCE(String s1, String s2) {

        int max = 0;
        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j < s1.length(); j++) {
                String actual = s1.substring(i, j + 1);
                if (contentIsTheSamePRESENCE(actual, s2)) {
                    max = Math.max(max, actual.length());
                    //break;no break, or you'll ommit letters in actual
                }
            }
        }
        System.out.println("Max size: " + max);
    }

    //Aux function correct
    public static boolean contentIsTheSamePRESENCE(String toTest, String original) {

        int[] freqs = new int[128];
        Arrays.fill(freqs, 0);

        for (int c : toTest.toCharArray()) {
            freqs[c]++;
        }

        for (int c : original.toCharArray()) {

            if (freqs[c] == 0) return false;//No me importa si son menos o más, solo presencia
            //al menos una vez los de s2 en toTest
        }
        return true;
    }

    //Abstract: CASO 2: (PRESENCIA Y CANTIDAD) Continuación del algorimo anterior:
    //Este es el caso más común que preguntan en entrevistas
    public static void longestSubstrLenghtContainingAllS2CharsPRESENCEANDQUANTITY(String s1, String s2) {

        int max = 0;
        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j < s1.length(); j++) {
                String actual = s1.substring(i, j + 1);
                if (containsPresenceAndQuantity(actual, s2)) {
                    max = Math.max(max, actual.length());
                }

            }
        }
        System.out.println("Size: " + max);

    }

    //"AABCFG","AFV"
    public static boolean containsPresenceAndQuantity(String actual, String s2) {

        int[] freq1 = new int[128];
        int[] freq2 = new int[128];
        Arrays.fill(freq1, 0);
        Arrays.fill(freq2, 0);

        for (char c : actual.toCharArray())
            freq1[c]++;

        for (char c : s2.toCharArray())
            freq2[c]++;

        for (char c : s2.toCharArray()) {
            if (freq1[c] < freq2[c]) return false;// < implica que hay presencia pero no cantidad exacta
            //POR EJEMPLO: actual="ABCD", s2="ABC", sub es correcta tiene toda la presencia de s2 pero sub tiene
            //más chars
            //Si actual tiene menos de lo que necesita s2, falla por eso el menor
            //otro ejemplo:
            //actual=ABC, s2=AABC, actual no alcanza, es decir agun char de actual es menor que el s2
            //AUN SI SON IGUALES ==, actual puede tener más que s2 por eso nos interesa evaluar que actual
            //tenga no menos de las necesarias de s3
            //Otro ejemplo:
            //sub=AABCDE, s2=ABC, sub es valida contiene cada char y niunguno es menor que el de s2
            //Otro: sub=AAAA, s2=AA, sub es valida porque auqnue sub tiene más A, ya habíamos dicho que letras de
            //más no cuentan
            //Este es el caso más común en entrevistas
        }
        return true;

    }

    public static void containsPresenceAndQuantityPRACTICE1(String s1, String s2) {


    }

    //Abstract: CASO 3: (EXACTAMENTE LO MISMO PERO ES NECESARIO IMPLEMENTARLO POR SI ES UN
    //ANAGRAMA) ( CASO != ), Y NO PERMITE MÁS QUE LAS MISMAS LETRAS
    public static void longestSubstrLenghtContainingAllS2CharsEXACTLYANAGRAM(String s1, String s2) {

        int max = 0;
        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j < s1.length(); j++) {
                String actual = s1.substring(i, j + 1);
                if (containsExactlyTheSame(actual, s2)) {
                    max = Math.max(max, actual.length());
                } else {
                    System.out.println("Not the same");
                    return;
                }
            }
        }
        System.out.println("Size" + max);
    }

    public static boolean containsExactlyTheSame(String actual, String s2) {

        int[] freq1 = new int[128];
        int[] freq2 = new int[128];
        Arrays.fill(freq1, 0);
        Arrays.fill(freq2, 0);

        for (char c : actual.toCharArray())
            freq1[c]++;

        for (char c : s2.toCharArray())
            freq2[c]++;

        for (int i = 0; i < 128; i++) {//NO (char c : s2.toCharArray()), porque se salta letras
            //aqui comparas las 128 ascii para no saltarte ninguna
            if (freq1[i] != freq2[i]) return false;
        }

        return true;

    }

    //Abstract:longestSubStrNoRepeatedCharsBruteForcePractice1
    //Efficacy: 100%
    //Time Efficiency: O(n^2)
    //Space Efficiency:
    //Pattern: bruteforce
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: yes For Optimization: no
    //Example data to test: abcdba
    //Output: 4
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //for min sub str just use Math.min
    public static void longestSubStrNoRepeatedCharsBruteForcePractice1(String s) {

        int maxLen = 0;
        //Typical bruteforce pattern: two nested fors with aux data structure to count
        for (int i = 0; i < s.length(); i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                if (seen.contains(s.charAt(j))) break;//is easier than sliding window, no need to shrink
                //just discard
                seen.add(s.charAt(j));
                maxLen = Math.max(maxLen, j - i + 1);//for min sub str just use Math.min, also easier
            }
        }
        System.out.println("maxLen: " + maxLen);
    }


    //Abstract: minimunSubstringInS1ThatContainsAllS2Chars (the substring in s1 can contain extra chars, this
    //is because of definition of substring)
    //Efficacy: 100%
    //Time Efficiency:O(n^3) (can be reduced to n^2 and with sliding window to n)
    //Space Efficiency: O(c)
    //Pattern: brute force
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: yes For Optimization: no
    //Example data to test: ADOBECODEBANC, ABC
    //Output: BANC
    //Documentation Quality:
    //Trustable: yes
    //Additional data or observations:
    //i won to IA in pure logic and calculous
    public static void minimunSubstringInS1ThatContainsAllS2Chars(String s1, String s2) {

        int minLen = Integer.MAX_VALUE;//initial value should be enormous so you can shrink it
        List<String> prospects = new ArrayList<>();
        int[] s1Freq = new int[26];
        int[] s2Freq = new int[26];
        Arrays.fill(s1Freq, 0);
        Arrays.fill(s2Freq, 0);

        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            s2Freq[c - 'A']++;
        }

        for (int i = 0; i < s1.length(); i++) {
            for (int j = i; j < s1.length(); j++) {
                String s = s1.substring(i, j + 1);
                if (validSubStr(s, s2Freq)) {
                    prospects.add(s1.substring(i, j + 1));
                    minLen = Math.min(minLen, j - i + 1);//Aguas, max va a contar subcadenas como BBDCA como valida
                    //y para max lo es
                }
            }
        }

        for (String s : prospects)
            if (s.length() == minLen)
                System.out.println(s);

    }

    //Ok aux function of the prvious algorithm
    public static boolean validSubStr(String s1Sub, int[] s2Freqs) {

        int[] s1SubFreqs = new int[26];
        Arrays.fill(s1SubFreqs, 0);
        for (int i = 0; i < s1Sub.length(); i++) {
            char c = s1Sub.charAt(i);
            s1SubFreqs[c - 'A']++;
        }
        for (int i = 0; i < 26; i++) {
            if (s2Freqs[i] != 0)
                if (s1SubFreqs[i] != s2Freqs[i]) return false;
        }
        return true;
    }

    //********************IMPORTANT: Search for a substring with a criteria: Sliding window
    //List all substrings: Double bucle
    //Frequency or lightweight operations: map
    //List all subsecuencies: trees and O(2^n), or bitmask

    //***************** CORRECT ANSWER (ALGORITMO DE LLAVES)
    //Abstract: search the longest substr with at most k chars different, NOT list all substrs
    //Qualifications
    //Efficacy:10/10
    //Efficiency: 10/10
    //Complexity: O(n)
    //Made by: Me
    //Trustable: YES
    //Method to solve: Sliding window
    //Limitations: Only gets longest substr with at most k chars different, cannot list all substrs
    //because overlaps and before substrs are lost when we move left++;
    public static void longestSubStrNoMorekCharsDistinctPractice1(String s, Integer k) {

        //We are gonna use a Map to because remove, size() y otras operaciones no requieren de bucle
        //interno y reduce la complejidad de O(n) a O(1). Con el for externo de register.size la complejidad
        //es O(n), si hubiesemos usado lista y hecho size, seria otro O(n) lo que nos incrementa a O(n2).
        //List<Character> register = new ArrayList<>(); //No
        if (k == 0 || s.isEmpty()) return;
        int max = 0, left = 0;
        Map<Character, Integer> register = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            register.put(c, register.getOrDefault(c, 0) + 1);
            if (register.size() > k) {

                char l = s.charAt(left);
                register.put(l, register.get(l) - 1);
                if (register.get(l) == 0) {
                    register.remove(l);
                }
                left++;

            }
            max = Math.max(max, right - left + 1);//El size del substr siempre en este caso se saca de los punteros
            //no del mapa registro, el mapa puede contiene por ejemplo una sola b para todas las b's y los
            //punteros si cuentan todas las b's
            //El +1 es porque los indices son inclusivos.
        }
        System.out.println("Max substr size with no more k chars distinct: " + max);
    }

    //WRONG, use while instead of if
    //Practice 2 of the above algorithm, is correct also.
    public static void longestSubStrNoMorekCharsDistinctPractice2(String s, Integer k) {

        if (k == 0 || s.isEmpty()) return;
        int max = 0;
        int left = 0;
        Map<Character, Integer> register = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            register.put(c, register.getOrDefault(c, 0) + 1);
            if (register.size() > k) {
                char l = s.charAt(left);
                register.put(l, register.get(l) - 1);
                if (register.get(l) == 0) register.remove(l);
                left++;//you move left++ before the Math.max, so no need of right--, because max is always updated
                //so the next characterr taken from right is not repetitive
            }
            max = Math.max(max, right - left + 1);//No need of right--, due that we calculate max from the actual
            //window not from the register map. And max will always contain the maximun window size
            //that won't surpass k different chars. This is because if it surpasses k chars we move left++
            //in the before step. Map is only to count the keys, even if it reflects the actual window content.
        }
        System.out.println("Max size: " + max);
    }

    //Abstract: shortestSubsutringAtMostKCharsDifferentSW
    //Efficacy: 100/100
    //Time Efficiency: O(n)
    //Space Efficiency: O(c)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: No, sliding window has so much invariants
    //for optimization: yes
    //Example data to test: ABBCDDEEFFGH, k=3
    //Output: min: 1 A
    //Documentation Quality: 100/100
    //Trustable: yes
    //Additional data:
    //La palabra  "at most" trivializa la solución, ya que la subcadena más corta con al menos k chars diferentes
    //es siempre la de longitud 1, así que te va a imprimir solo min: 1 A
    //imprime 1 A porque se añade al principio sin recortar porque no pasa por el while
    //entonces A es la unica que cumple con min=1
    //RECUERDA: esto solo imprime A porque es la unica que cumple con min=1, todas las demas como AA, AAB, etc
    //no cumplen con min=1, es decir sliding window no está diseñada para enumerar cadenas por eso habría
    //que meterle más código si quieres que imprima todas las de longitud 1, sliding window busca en ventanas
    //que tienen el optimo no todas, se sacrifica ennumeración por eficiencia, en fuerza bruta
    //si ennumera todas, y aunque es posible ennumerar todas hay que meterle más codigo
    public static void shortestSubsutringAtMostKCharsDifferentSW(String s, int k) {

        int min = s.length();
        int left = 0;
        Map<Character, Integer> map = new HashMap<>();
        List<String> prospects = new ArrayList<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);//1.-Extract
            map.put(c, map.getOrDefault(c, 0) + 1);//As for this is important frequencies, map has
            //to contain exactly the content of the window.
            while (map.size() > k) {//2.-what you have to do? shrink. when? when you have more than ATMOSTKCHARSDIFFERENT
                char l = s.charAt(left);
                map.put(l, map.get(l) - 1);
                if (map.get(l) == 0) map.remove(l);
                left++;
            }
            prospects.add(s.substring(left, right + 1));
            min = Math.min(min, right - left + 1);//3.-Recalculate min each time left is at correct position
            //inside this if, because if not it will shrink even for invalid substrs
        }
        System.out.println("Min: " + min);
        for (String t : prospects) {
            if (t.length() == min) System.out.println(t);
        }
    }

    //********************  LOS SIGUIENTES 3 ALGORITMOS SON LOS MEJORES IMPLEMENTADOS EN VENTANA DESLIZANTE

    //Abstract: longest String with k changes (CharacterReplacement)
    //Efficacy: 100/100
    //Time Efficiency: O(n)
    //Space Efficiency: O(c)
    //Pattern: slinding window
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: No  For Optimization: Yes
    //Example data to test: "AABAAABAACD", 3
    //Output: 10
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data:
    //in this case we use frequencies array with mayus only, the only invalid condition
    //for the window is when windowsize - maxcharfreq > k changes, because the only valid substrings
    //are those that has == changes, we continue out of the if always because in some point the
    //window will reach the maximum size, so we will log the maximum size in some point
    //also max is calculated when the window size has < k changes but this value will be overwritten when
    //we have max str size with exact k changes. For < k changes, it will ignore if and continue adding chars

    //in digest, //< k and == k will be always logged but never > k
    public static void longestCharacterReplacement(String s, int k) {
        int left = 0;
        int maxLen = 0;
        int maxFreq = 0;

        int[] freqs = new int[26];//for mayus only
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freqs[c - 'A']++;
            maxFreq = Math.max(maxFreq, freqs[c - 'A']);
            while ((right - left + 1) - maxFreq > k) {//could be "if" as well, due that only one char is removed each time
                freqs[c - 'A']--;
                left++;
            }
            //< k and == k will be always logged but never > k
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("Maxlen: " + maxLen);

    }

    //Abstract: longestSubstringWithAtMostKDistinctChars
    //Efficacy: 100/100
    //Time Efficiency: O(n)
    //Space Efficiency: O(c)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: maybe For Optimization: yes
    //Example data to test: AAABBBCCCDDDDEEEEFFFGGG, 4
    //Output: 14
    //Documentation Quality: 100/100
    //Trustable: yes
    //Additional data:
    //All of main 3 sliding window algorithms uses while, no repeated, longest with at most k and longest
    //char replacement
    public static void longestSubstringWithAtMostKDistinctChars(String s, int k) {
        int left = 0;
        int maxLen = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            while (map.size() > k) {
                char l = s.charAt(left);
                map.put(l, map.get(l) - 1);
                if (map.get(l) == 0) map.remove(l);
                left++;
            }
            //< k and == k will be always logged but never > k
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("Maxlen: " + maxLen);
    }

    //Abstract: longestSubStrNoRepeatedChars (seen)
    //Efficacy: 100/100
    //Time Efficiency: O(n)
    //Space Efficiency: O(c)
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: B
    //Best Version?: For interviews: yes  For Optimization: yes
    //Example data to test: abcdeefb
    //Output: 5
    //Documentation Quality: 100/100
    //Trustable: yes
    //Additional data:
    public static void longestSubStrNoRepeatedChars(String s) {
        int left = 0;
        int maxLen = 0;
        Set<Character> seen = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (seen.contains(c)) {//Recortas por la izquierda mientras el caracter repetido exista
                char l = s.charAt(left);
                seen.remove(l);
                left++;
            }
            //si no esta repetido lo añades
            seen.add(c);
            //logeas siempre las ventanas sin repetidos
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("Maxlen: " + maxLen);
    }

    //***********************************END OF 3 ALGORITHMS*******************************************


    //WRONG ALGORITHM
    public static void longestSubstringWithNonRepeatingCharsSlidingWindow(String s) {
        //abcabcbb
        //zssapxyy
        HashSet<Character> window = new HashSet<>();//saves the non repeating chars
        int right = 0, left = 0;
        int maxlen = 0;

        while (right < s.length()) {
            char c = s.charAt(right);
            if (!window.contains(c)) {

                window.add(s.charAt(right));//add the noj repeating chars, in some moment the window will increase max size and save the max size in maxlen
                right++;
                maxlen = Math.max(maxlen, window.size());
            } else {

                window.remove(s.charAt(left));//remove repeated chars. The window will decrease size. We dont care the string but the size so this is ok
                left++;
            }

        }
        System.out.println("size: " + window.size());
    }

    //CORRECT: "seen" algorithm, but previously programmed and more robust.
    public static void longestSubstringWithNonRepeatingCharsSlidingWindowPractice2(String s) {

        if (s.isEmpty()) return;
        int max = 0;
        for (int start = 0; start < s.length(); start++) {
            Set<Character> seen = new HashSet<>();
            for (int end = start; end < s.length(); end++) {
                if (seen.contains(s.charAt(end))) {
                    max = Math.max(max, start - end + 1);
                    break;
                }
                seen.add(s.charAt(end));
            }
        }
        System.out.println("Max non repeating substr size: " + max);
    }

    //CORRECTO, PERFECTO
    //NO SE SALTA CARACTERES PORQUE EMPIEZA DESDE i Y SIEMPRE RECORRE TODOS LOS OVERLAPS
    //10/10 MADE BY ME, TRUSTABLE
    public static void longestSubstringLengthWithNoCharsRepeated(String s) {

        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            Set<Character> register = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                if (register.contains(s.charAt(j))) {
                    break;
                }
                register.add(s.charAt(j));
                max = Math.max(max, j - i + 1);
            }
        }
        System.out.println("Max substr len not rep chars: " + max);
    }

    //NO QUALIFICATIONS; NO TRUSTABLE
    public static void longestSubstringWithNoRepeatedCharsPractice4(String s1) {

        int left = 0;
        int max = 0;
        List<Character> charsRegister = new ArrayList<>();
        Map<Character, Integer> charsFrequencies = new HashMap<>();
        List<String> prospectAnswers = new ArrayList<>();
        for (int right = 0; right < s1.length(); right++) {

            char actualChar = s1.charAt(right);
            charsFrequencies.put(actualChar, charsFrequencies.getOrDefault(actualChar, 0) + 1);

//            String prospectAnswer = s1.substring(left, right);
//
//            String valid = analyzeRepeatedCharsInSubstring

            if (charsFrequencies.get(actualChar) > 1) {//repeated
                String prospectAnswer = s1.substring(left, right);
                prospectAnswers.add(prospectAnswer);
                max = Math.max(max, right - left);
                //charsFrequencies.remove(actualChar);//IMPORTANTE: se le debe de quitar el repetido
                //que NO siempre coincide al que left apunta
                //charsFrequencies.remove(prospectAnswer.charAt(0));
                charsFrequencies.clear();
                left = right - 1;
                right -= 2;//right-2, el que quitaste por la derecha y el del jump del siguiente for

            } else if (charsFrequencies.get(actualChar) == 1) {
                String prospectAnswer = s1.substring(left, right + 1);
                prospectAnswers.add(prospectAnswer);
                max = Math.max(max, right - left + 1);
                //charsFrequencies.clear();
                left++;

            }
        }

        AtomicBoolean repeated = new AtomicBoolean(false);
        charsFrequencies.forEach((k, v) -> {
            if (charsFrequencies.get(k) > 1) repeated.set(true);
        });

        if (!repeated.get()) {
            String prospectAnswer = s1.substring(left, s1.length());
            prospectAnswers.add(prospectAnswer);
            max = Math.max(max, s1.length() - 1 - left);
        }

        System.out.println("Max size: " + max);
        System.out.println("Answers: " + prospectAnswers);


    }

    //NO QUALIFICATIONS; NO TRUSTABLE
    public static void longestSubstrWithAtMostKDistinctCharsSlidingWindow(String s, Integer k) {
        if (s == null || s.length() == 0 || k == 0) return;
        Map<Character, Integer> countMap = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);

            //si hay más de k caracteres distintos mover left, misma teoria del algoritmo anterior
            while (countMap.size() > k) {

                char leftChar = s.charAt(left);
                countMap.put(leftChar, countMap.get(leftChar) - 1);
                if (countMap.get(leftChar) == 0) {

                    countMap.remove(leftChar);
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        System.out.println("Maxlen k distinct chars: " + maxLen);
    }

    //NO TRUSTABLE
    public static void longestSubstringWithouRepeatingCharsPractice1(String s) {

        HashSet<Character> window = new HashSet<>();

        int left = 0, right = 0;
        int maxLen = 0;

        while (right < s.length()) {

            char c = s.charAt(right);
            if (!window.contains(c)) {

                window.add(c);
                right++;
                maxLen = Math.max(maxLen, window.size());
            } else {

                window.remove(s.charAt(left));
                left++;

            }
        }
        System.out.println("Max lenght without repeating chars: " + window.size());

    }

    //ABBCDABAAHJKIO
    //WRONG ALGORITHM
    public static void longestSubstringWithouRepeatingCharsPractice2SlidingWindow(String s) {

        int max = 0;
        int left = 0;
        Set<Character> seen = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (seen.contains(c)) {
                left++;
                max = Math.max(max, right - left + 1);
                seen = new HashSet<>();
            } else seen.add(c);
        }
        System.out.println("Max: " + max);
    }


    //Abstract: longestSubstringNoRepCharsSlidingWindow
    //Efficacy: 10/10
    //Time Efficiency: O(n^2)
    //Space Efficiency: O(26)
    //Tested: YES
    //Best Version?: Yes for interviews
    //Example data to test: abbcdeeapoisjuuubvs
    //Documentation Quality: 10/10
    //Trustable: yes

    //Additional data:
    //This is a variant of sliding window where you don't use getOrDefault, but instead save the char c with
    //its right index, so the char in the map contains the last known position of c and not the amount of c.
    //This makes sense due that we don't care ab0ut how much c are rather when c repeats.

    //Sliding window general template:
    //public static <T> slidingWindow(VarArgs ...){
    //  int max/min=0;
    //  int left=0;
    //  for(...){
    //  char c = s.charAt(index);
    //  while(condition not met)//can be Math.max for fast jumps
    //   left++;
    //  }
    // max = Math.max(max, right-left+1);
    // }
    public static void longestSubstringNoRepCharsSlidingWindowGLOBALINDEX(String s) {
        int max = 0;
        int left = 0;
        Map<Character, Integer> seen = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (seen.containsKey(c))
                left = Math.max(left, seen.get(c) + 1);//saltas de golpe, aqui el entero representa el ultimo
            //indice global conocido . El +1 es para que se intercepte con right y siempre este contemplado
            //dentro de la ventana y evitar el right--
            seen.put(c, right);//c te deja reescribirlo por la naturaleza del map
            max = Math.max(max, right - left + 1);
        }
        System.out.println("Max: " + max);
    }

    //Abstract: shortestSubStrWithAtLeastKCharsDifferentSlidingWindow
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(c)
    //Pattern: sliding window/ventana deslizante
    //Tested: yes
    //Difficulty: A
    //Best Version?: Yes for interviews but bruteforce recommended for interview as it's so much easier
    //Example data to test: //ABCABCDGHSSSYYYZZZZABCDEBEFFFAA, K=5
    //Documentation Quality: 70/100
    //Trustable: Yes
    //Additional data:
    //Map has to contain exactly the window content if you need precise frequency, and remove letters
    //It doesnt needs to contain exactly the same if for example, map contains past info like last index seen
    //Hard to undrstand conceptually.
    public static void shortestSubStrWithAtLeastKCharsDifferentSlidingWindow(String s, int k) {

        //ABCABCDGHSSSYYYZZZZABCDEBEFFFAA, K=5
        int min = Integer.MAX_VALUE;
        int left = 0;

        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);

            while (map.size() >= k) {//quitas caracteres ya que la sub mas corta que contiene al menos k chars
                //es exactamente la que contiene k chars, asi que si es mas grande se recorta y cuando es
                //== se calcula también min de este modo no se pierden casos
                min = Math.min(min, right - left + 1);
                char l = s.charAt(left);
                map.put(l, map.get(l) - 1);
                if (map.get(c) == 0) map.remove(c);
                left++;//mover varias veces left no te hace perder overlaps pues cuando right avanzó
                //ya fueron evaluadas
            }
        }
        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }


    //Abstract: shortestSubstringWithAtLeastKCharsDifferentBRUTEFORCE
    //Efficacy: 100/100
    //Time Efficiency: O(n^2)
    //Space Efficiency: O(c)
    //Pattern: bruteforce
    //Tested: yes
    //Best Version?: yes for avoiding errors at interview
    //Example data to test: abbcdeeapoisjuuubvs, k=3
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data:
    //The shortest string containing at least
    //k chars is exactly the one containing k chars different. Be careful with the definition of
    //the problem can be tricky.
    //
    //Each string is different so a for to count
    // the characters of each one is needed.
    //The most internal for is constant not n, it will execute max k times for each iteration of the
    //immediate external for loop, so complexity will be O(k*n^2)
    public static void shortestSubstringWithAtLeastKCharsDifferentBRUTEFORCE(String s, int k) {

        List<String> prospects = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> register = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                String actual = s.substring(i, j + 1);
                for (int m = 0; m < actual.length(); m++) {//Each string is different so a for to count
                    // the characters of each one is needed.
                    //This for is constant not n, it will execute máx k times for each iteration of the
                    //immediate external for loop, so complexity will be O(k*n^2)
                    register.put(actual.charAt(m), register.getOrDefault(actual.charAt(m), 0) + 1);
                }
                if (register.size() == k) {
                    prospects.add(actual);
                    break;
                }
            }
        }
        System.out.println("Min: " + k + ", same as given k.");//the sortest string containing at least
        //k chars is exactly the one containing k chars different. Be careful with the definition of
        //the problem can be tricky.
        for (int i = 0; i < prospects.size(); i++) {
            System.out.println(prospects.get(i));
        }
    }

    //Abstract: longest substr with at most k chars different
    //No repeating chars versions is with Set
    //Lessons learned:
    //You cannot force sliding window when it will make you fail.
    //At this algorithm, we discovered sliding window works well with algorithms
    //that doesnt need backtracking, (check previous states), because in this
    //case you will never know where to move left pointer pointer being able to adjust the map to th real content
    //to discover where is the first apparition of the faulting char, but you can do that increasing
    //complexity, the real problem is you'll never know what to delete at map to adjust it
    //to the pointers content, because you dont have back registering

    //So you'll need next approach, bruteforce with frequency. You don't need left pointer because
    //j index works as it and it will consider all strings, and the frecuency map will
    //be reset each time you find a fault char or reach the end of str

    //Efficacy: 10/10
    //efficiency T(n) = O(n^2)
    //Mabe by: FULLY ME
    //Trustable: YES
    //Tested: YES
    public static void longestSubstringAndLengthAtMostKCharsRepeated(String s, int k) {

        //Pattern: two fors and one map, the rest are max size calculus and all the complying strings
        int max = 0;
        List<String> prospectAnswers = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> register = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                register.put(c, register.getOrDefault(c, 0) + 1);
                if (register.get(c) >= k) {
                    prospectAnswers.add(s.substring(i, j + 1));
                    max = Math.max(max, j - i + 1);
                    break;
                }
            }
        }
        System.out.println("Max str size: " + max);
        for (int i = 0; i < prospectAnswers.size(); i++) {
            if (prospectAnswers.get(i).length() == max)
                System.out.println(prospectAnswers.get(i));
        }

    }

    //ABCAABBCC
    //BFANUCAAAH
    public static void longestSubstringLengthAtMostKCharsRepeated(String s, int k){

        int left=0;
        int maxLen=0;
        Map<Character, Integer> map = new HashMap<>();
        for(int right=0;right<s.length();right++){
            char c= s.charAt(right);
            map.put(c, map.getOrDefault(c, 0)+1);
            boolean exceeded = false;
            char charExceeded = '\0';
            for(var tuple : map.entrySet()){
                if(tuple.getValue() > k){//-1 porque la primera repetida no se cuenta, por defincion
                    //el primero es lo que se tiene, el excedente es repetido, piensa en cartas de yugi
                    exceeded = true;
                    charExceeded = tuple.getKey();
                }
            }
            if(exceeded) {
                while (s.charAt(left) != charExceeded) {
                    map.put(charExceeded, map.get(charExceeded) - 1);
                    if (map.get(charExceeded) == 0) map.remove(charExceeded);
                    left++;
                }
            }
            maxLen = Math.max(maxLen, right-left+1);
        }
        System.out.println("Maxlen: "+maxLen);
    }

    //Abstract:longestSubstringLenghtNoMoreKCharsRepeated
    //es decir la subcadena más larga con no más de k caracteres repetidos.
    //ojo, por ejemplo AAAA tiene 3 caracteres repetidos y un original, por lo que si k=2, el tamaño
    //de la ventana será 3, y ese sera el resultado
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(m), donde m es el tamaño del mapa que depende de la cadena, m==n solo en el ultimo
    //caso donde el mapa se llena completamente de todos los catracteres
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: S-
    //Best Version?: For interviews: probably if you dominate it. For Optimization: yes
    //Example data to test: s=AAAA, k=2
    //Output: 3
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations: read carefully the comments
    //Este algoritmo cuenta todos los duplicados, por ejemplo AAAA tiene 3 duplicados y ABBCC tiene 2, la
    //segunda B y la segunda C
    public static void longestSubstringLenghtNoMoreKCharsRepeated(String s, int k){
        int maxLen=0, left=0, duplicates=0;
        Map<Character, Integer> freqs = new HashMap<>();
        for(int right=0;right<s.length();right++){
            char c = s.charAt(right);
            freqs.put(c, freqs.getOrDefault(c, 0)+1);
            if(freqs.get(c) > 1){;//no cuenta la primera aparicion ejemplo AAAA
                //k=2 el resultado sera 3, por eso el caracter empieza a ser duplicado si es > 1
                duplicates++;
            }
            while(duplicates > k){//AAAA k=2, en la cuarta A la cadena ya es invalida por que tiene 1 original
                //y 3 repetidos. El while es la pregunta global si la ventana es invalida,
                char l = s.charAt(left);
                if(freqs.get(l) > 1) duplicates--;//el if sirve para saber si el caracter
                //actual es un duplicado, pues para hacer duplicates--; necesitas sacar un duplicado porla
                //izquierda y no un random que no lo sea.

                //Es decir, el de la izquierda es un duplicado? entonces duplicates--. Duplicates siempre necesita
                //reducirse y esta es la única forma.

                freqs.put(l, freqs.get(l)-1);//sea o no duplicado vamos a sacar uno por la izquierda
                //para aproximarnos a la cantidad validad de duplicados, decrementamos la frecuencia de l en 1
                left++;//sacamos sea o no
            }
            maxLen = Math.max(maxLen, right-left+1);//calcular siempre el max garantiza que siempre
            //todas las ventanas se les calcule su tamaño, es decir no te saltas lka primra cadena
            //A=0, A=1, A=2 aunque hayas hecho left++ y sacado la A=0, porque
            // siempre cae en el max cuando right=2 entonces la primera cadena no se pierde.


        }
        System.out.println("Maxlen: "+maxLen);
    }

    //Abstract: longestSubstringNoMoreKCharApparitons
    //Efficacy: 100%
    //Time Efficiency: O(n*l) donde l es las veces que se ejecuta el while que en general siempre es < n
    //entonces O(n)
    //Space Efficiency: O(c) porque removemos caracteres nunca llega a ser n
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: A+
    //Best Version?: For interviews: maybe if you remember it. For Optimization: yes
    //Example data to test: CAABABBB, k=3
    //Output: r=5
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //Ten cuidado con el signo de la condición de la ventana inválida
    public static void longestSubstringNoMoreKSameCharApparitons(String s, int k){

        int left=0;
        int max=0;
        Map<Character, Integer> freq = new HashMap<>();
        for(int right=0;right<s.length();right++){
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c,0)+1);
            while(freq.get(c) > k){//AGUAS con el símbolo
                //más de k la vuelve invalida, pero si permite == k o <, por eso el >
                char l = s.charAt(left);
                freq.put(l, freq.get(l)-1);
                if(freq.get(l) == 0) freq.remove(l);
                left++;
            }
            max=Math.max(max, right-left+1);//siempre calculamos, pero al final en algún punto tendremos la ventana
            //valida más grande
        }
        System.out.println("max: "+max);
    }


    //CORRECT, but a practice one
    //VERSION REFINADA ALTAMENTE CONFIABLE
    public static void longestSubstringWithAtMostKCharsDistinctPractice1(String s, Integer k) {


        Map<Character, Integer> countMap = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);

            if (countMap.size() > k) {//USE IF NOT WHILE; WE NEED IF BECAUSE WE ADD AND REMOVE ONE BY ONE
                //so it reduces complexity to n, also because we need only one char to violate the condition

                char charToRemove = s.charAt(left);
                countMap.put(charToRemove, countMap.get(c) - 1);
                if (countMap.get(charToRemove) == 0) {

                    countMap.remove(charToRemove);
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);//La forma de quitar el right-- es SIEMPRE
            //calcular maxlen y que maxlen refleje estrictamente lo que se encuentran entre los punteros
            //asi si añades right al siguiente bucle ese tamaño siempre será considerado al final
        }
        System.out.println("Maxlen: " + maxLen);


    }


    //Abstract: shortest substring with at most k chars different
    //Efficacy: 10/10
    //Time Efficiency: T(n) = O(n^2)
    //Space Efficiency: S(n) = O(c) (52 mayus chars)
    //Tested: YES
    //Best Version?: YES FOR INTERVIEWS
    //Example data to test:
    //AABBCCAAAABBBBCCCDABCAABBCCBABC
    //AAABBBCCCAABBCC
    //Documentation Quality: 10/10
    //Trustable: YES
    public static void shortestSubStringWithMinimumKCharsDifferent(String s, int k) {

        int min = s.length();
        List<String> prospects = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> freq = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                freq.put(c, freq.getOrDefault(c, 0) + 1);
                if (freq.size() >= k) {//At MOST is the condition, it means less or equal
                    min = Math.min(min, s.substring(i, j + 1).length());
                    prospects.add(s.substring(i, j + 1));
                }
            }
        }
        System.out.println("*****min" + min);
        String result = "";
        for (String prospect : prospects) {
            if (prospect.length() == min)
                System.out.println(prospect);
        }

    }

    //Abstract: Delete repeated words in an array of strings
    //Efficacy: 100/100
    //Time Efficiency: T(n) = O(n^2)
    //Space Efficiency: T(n) = O((a+b+c+...)*n^2) = O(n^2)
    //Tested: YES
    //Best Version?: IT CAN BE MODIFIED TO PRESERVE ORDER, BUT IS GOOD RIGHT NOW
    //Example data to test:
//    String[] data = new String[9];
//    data[0]="hello";
//    data[1]="hello";
//    data[2]="hello";
//    data[3]="how";
//    data[4]="how";
//    data[5]="are";
//    data[6]="are";
//    data[7]="you";
//    data[8]="you";
    //Documentation Quality: 100/100
    //Trustable: YES
    //Additional data: Can be modified to preserve word order
    public static void deleteRepeatedWords(String[] words) {


        Map<String, Integer> freqs = new HashMap<>();
        Map<String, Integer> preresult = new HashMap<>();
        for (String word : words)
            freqs.put(word, freqs.getOrDefault(word, 0) + 1);
        for (var tuple : freqs.entrySet()) {
            for (int i = 0; i < tuple.getValue() - 1; i++) {
                preresult.put(tuple.getKey(), preresult.getOrDefault(tuple.getKey(), 0) + 1);
            }
        }
        List<String> result = new ArrayList<>();
        for (var entry : preresult.entrySet())
            result.add(entry.getKey());
        for (int i = 0; i < result.size(); i++)
            System.out.print(result.get(i) + ", ");


    }

    //WRONG, left=right implies skipping overlapsx
    public static void shortesSubstringContainingAllCharsSlidingWindowPractice1(String s1, String s2) {
        //initial conditions:
        //Ordered? Non, All Continous? Non,  Repeated? Non,  Non Repeated and separated? yes


        int left = 0;
        int minleft = 0;
        //abacxyccabbaa
        //abc
        List<String> prospectStrings = new ArrayList<>();
        for (int right = 0; right <= s1.length(); right++) {

            String prospectString = s1.substring(left, right);
            if (stringAContainsAllCharsOfStringBOnce(prospectString, s2)) {

                prospectStrings.add(prospectString);
                left = right;
            }
        }
        String answer = prospectStrings.get(0);
        Integer minSize = answer.length();
        for (String prospect : prospectStrings) {

            if (prospect.length() < minSize) {

                answer = prospect;
                minSize = answer.length();
            }
        }

    }

    //WRONG
    private static boolean stringAContainsAllCharsOfStringBOnce(String s1, String s2) {

        Map<Character, Integer> countMap = new HashMap<>();
        Map<Character, Integer> countMap2 = new HashMap<>();
        for (int index = 0; index <= s1.length(); index++) {
            countMap.put(s1.charAt(index), countMap.getOrDefault(s1.charAt(index), 0) + 1);
        }
        for (int index = 0; index <= s2.length(); index++) {
            countMap2.put(s2.charAt(index), countMap2.getOrDefault(s2.charAt(index), 0) + 1);
        }
        for (int index2 = 0; index2 <= s2.length(); index2++) {
            if (!countMap.containsKey(s2.charAt(index2))) return false;
        }
        for (int index3 = 0; index3 <= s1.length(); index3++) {
            if (countMap.get(s1.charAt(index3)).equals(countMap2.get(s1.charAt(index3)))) return false;
        }
        return true;

    }


    public static void longestRepeatingCharReplacementPractice1(String s, Integer k) {

        int maxCharFreq = 0;
        int maxWindowSize = 0;
        int left = 0;

        Map<Character, Integer> countMap = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
            maxCharFreq = Math.max(maxCharFreq, countMap.get(c));//max char freq to know which char to change

            while ((right - left + 1) - maxCharFreq > k) {
                char charToRemove = s.charAt(left);
                countMap.put(charToRemove, countMap.get(charToRemove) - 1);
                if (countMap.get(charToRemove) == 0) {

                    countMap.remove(charToRemove);
                    left++;//remove if not enough change spaces
                }

            }
            maxWindowSize = Math.max(maxWindowSize, right - left + 1);
        }
        System.out.println("Max replacement window size: " + maxWindowSize);

    }

    //*********** CORRECT ANSWER
    //Abstract: Este algorimo solo calcula la longitud de la ventana con la subcadena más larga que permite
    //exactamente k cambios para que toda la subcadena se vuelva de una sola letra, NO las lista ni la registra
    //Qualifications:
    //Efficacy: 10/10
    //Efficiency: 10/10
    //Complexity: O(n)
    //Trustability: ok
    //made by: Me
    //Tested: Still Yes


    //*********************** >K ALGORITHM
    public static void longestRepeatingCharReplacementPractice2(String s, Integer k) {

        int max = 0, left = 0, maxFreq = 0, maxLen = 0;
        Map<Character, Integer> testRegister = new HashMap<>();
        for (int right = 0; right < s.length(); right++) {
            char charToTest = s.charAt(right);
            testRegister.put(charToTest, testRegister.getOrDefault(charToTest, 0) + 1);

            maxFreq = Math.max(maxFreq, testRegister.get(charToTest));//always takes the max frequency no matter the char
            int windowSize = right - left + 1;
            int availableChanges = windowSize - maxFreq;
            if (availableChanges > k) {
                char leftChar = s.charAt(left);
                testRegister.put(leftChar, testRegister.get(leftChar) - 1);
                //y si el caracter tiene 0, eso no cuenta para el conteo de frecuencia por eso no se remueve
                //el char si su valor es 0, solo se le resta 1 por mover left++
                left++;
            }
            if (availableChanges == k)//solo si la ventana permite los k cambios calculamos la longitud
                maxLen = Math.max(maxLen, right - left + 1);
            //si availableChanges<k, seguimos avanzando hasta que sean igual a k
        }

    }


    public static void subarraySumEqualsK(int[] nums, int k) {

//    Contexto general
//
//    Queremos contar cuántos subarreglos (segmentos continuos del arreglo) tienen una suma igual a k.
//
//    Ejemplo:
//    nums = [1, 2, 3], k = 3
//    Los subarreglos que suman 3 son:
//
//[1, 2] (1+2=3)
//
//            [3]
//
//    Resultado → 2
//
// Idea de "prefix sum"
//
//    Un prefix sum es la suma de todos los elementos desde el inicio hasta cierta posición.
//
//    Si tenemos:
//
//    nums = [1, 2, 3, 4]
//    prefixSum en cada punto:
//    índice 0 → 1
//    índice 1 → 1+2 = 3
//    índice 2 → 1+2+3 = 6
//    índice 3 → 1+2+3+4 = 10
//
//
//    Entonces prefixSum[i] = suma de nums[0] hasta nums[i].
//
// ¿Cómo se usa esto?
//
//    Supongamos que estamos en el índice actual i, y la suma hasta aquí es currentSum.
//
//    Queremos saber:
//
//¿existe algún índice anterior j tal que la suma del subarreglo entre j+1 y i sea igual a k?
//
//    Matemáticamente:
//
//    sum(nums[j+1...i]) = k
//
//
//    Pero también sabemos:
//
//    sum(nums[j+1...i]) = prefixSum[i] - prefixSum[j]
//
//
//    Por lo tanto:
//
//    prefixSum[i] - prefixSum[j] = k
//
//
//    Si despejamos:
//
//    prefixSum[j] = prefixSum[i] - k
//
//  Aquí entra la línea mágica:
//    int target = currentSum - k;
//
//
//  Esta línea está buscando si existe un prefix sum anterior igual a currentSum - k.
//
//            currentSum es la suma total hasta el índice actual.
//
//    Si en algún momento anterior ya habíamos obtenido una suma target = currentSum - k,
//            eso significa que desde ese punto hasta el actual hay un subarreglo que suma k.
//
// Ejemplo real paso a paso
//    nums = [1, 2, 3]
//    k = 3
//
//    Iteración	num	currentSum	target = currentSum - k	HashMap (prefixSum → veces visto)	Subarrays encontrados
//    inicio	—	0	—	{0:1}	0
//    1	1	1	-2	{0:1, 1:1}	0
//    2	2	3	0	{0:1, 1:1, 3:1}	+1 (porque 0 existe)
//    3	3	6	3	{0:1, 1:1, 3:1, 6:1}	+1 (porque 3 existe)
//
//    Resultado final = 2 subarreglos
//
// En resumen
//
//    La línea:
//
//    int target = currentSum - k;
//
//
//    significa literalmente:
//
//“Estoy buscando si hay algún punto anterior donde la suma acumulada haya sido currentSum - k, porque si lo hubo, el tramo entre ese punto y este suma exactamente k.”

        HashMap<Integer, Integer> prefixSum = new HashMap<>();
        prefixSum.put(0, 1);//there is 1 way to get a 0 sum, if the nums array is empty, this is a register of how
        //many arrays gives you a sum (sum, amountOfArrays)

        int currentSum = 0;
        int count = 0;

        for (int num : nums) {

            currentSum += num;//for every size of prefix

//            Entonces, prefixSum[i] - prefixSum[j] = k
//            Es como decir área a menos área b = k
//            la resta es necesaria por la naturaleza de la operación,
//            ya que buscamos un área la cual si le restamos otra nos debe dar k (yo lo visualizo todo como una barra, la cual se decrementa
//            dependiendo de la resta, el inicio y fin de las dos subareas son los intervalos de los arreglos)
//            Despejamos prefix[j] por que es el intervalo incógnita, el que buscamos para que la ecuación tenga sentido, o sea, sea igual a k
//            Y así buscamos todos los prefix[j] que hagan que la ecuación sea igual a k
            //entonces como dijimos, buscamos todos los prefixSum[j] = k - prefixSum[i]
            //prefixSum[j] = prefixSum[i] - k
            int target = currentSum - k;
            //si target es valido para que la ecuacion tenga sentido aparecera n veces validas, se incrementa count n veces
            if (prefixSum.containsKey(target)) {

                count += prefixSum.get(target);//si tiene el target actual aumentar count que es el numero de arreglos que suman k
            }
            //si target no hace valida la ecuacion solo se guarda una vez si es valido se increementa count
            prefixSum.put(currentSum, prefixSum.getOrDefault(currentSum, 0) + 1);

        }
        System.out.println("Count: " + count);

//        System.out.println(subarraySum(new int[]{1, 1, 1}, 2)); // 2
//        System.out.println(subarraySum(new int[]{1, 2, 3}, 3)); // 2: [1,2] y [3]
//        System.out.println(subarraySum(new int[]{3, 4, 7, 2, -3, 1, 4, 2}, 7)); // 4


    }

    //Abstract: same than before but with bruteforce/sliding window
    //IMPORTANT RATIONALIZATION: THIS ALGORITHM IS NOT FUNCTIONAL WITH NEGATIVES
    //AND YOU HAVE THE PROBLEM THAT YOURE MIXING SLIDING WINDOW+BRUTE FORCE.
    //THAT MAKES YOU USE right--; WHICH BREAKS THE NATURAL PROGRESSION OF THE FOR LOOP
    //TRUSTABLE: WRONG
    public static void subarraySumEqualsKBruteForce(int[] nums, int k) {

        int left = 0;
        int result = 0;
        for (int right = 0; right < nums.length; right++) {

            int actualSum = 0;
            for (int i = left; i <= right; i++) {
                actualSum += nums[i];
            }
            if (actualSum == k) {
                left++;
                result++;
                right--;
            } else if (actualSum > k) {
                left++;
                right--;
            }
            //else actualSum < k : continue
        }
        System.out.println("Arrays: " + result);
    }

    //******************* CORRECT ANSWER
    //THIS ONLY USES BRUTEFORCE, NO SLIDING WINDOW TO AVOID ABNORMAL LOOP CONTROL LIKE RIGHT--
    //THIS WORKS EVEN FOR NEGATIVES
    //THIS METHOD IS ALSO FOR TRUNCATED BY LEFT, AS EVERY ARRAY IS CONTIGUOUS, EACH TIME YOU MOVE
    //THE END POINTER, YOU WILL GET ONLY ONE SUBARRAY THAT MATCHES K, BUT AS YOU MOVE END TO
    // THE RIGHT FOR EACH ELEMENT, YOU WILL ALWAYS GET ALL THE NUMBER OF VALID ARRAYS.

    //COMPLEXITY: O(n^2)
    //TRUSTABLE: YES
    //QUALIFICATIONS: 10/10
    //UNDERSTANDABILITY: 10/10
    //ALGORITHM: DOUBLE FOR TRUNCATED BY LEFT AND ACCUMULATIVE
    public static void subarraySumEqualsKBruteForcePractice1(int[] nums, int k) {

        int result = 0;
        for (int start = 0; start < nums.length; start++) {
            int sum = 0;
            for (int end = start; end < nums.length; end++) {
                sum += nums[end];
                if (sum == k) result++;
            }
        }
        System.out.println("arrays: " + result);

    }

    //Longest Repeating Character Replacement

    //Abstract:
    //given a MAYUS string s, find the longest substring which can use at most k character changes (no matter if repeated or no)
    //so you for the longest substring with the most characters repeated
    //Example:
    //s=AABAC, k=2, longestSubstr = AAAAA, maxLength=5
    //s=AABA, k=1, longestSubstr=AAAA, maxLenght=4
    public static void longestRepeatingCharacterReplacementPractice1(String s, Integer k) {

        int[] counter = new int[26];//saves each mayus char frequency
        int left = 0, maxCharFrequency = 0, maxSubstrLenght = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            counter[c - 'A']++;//'A'-'A'=0++=1, 'B'-'A'= 68-87=1++=2 -> you create an index for each letter and increase it
            //to count frequency of each char inside the window
            maxCharFrequency = Math.max(maxCharFrequency, right - left + 1);//to use in the while condition

            while ((right - left + 1) - maxCharFrequency > k) {//if the window size - the max appearing char (example A) is biggest than the allowed changes (k)
                //in the next instructions take it out
                //Example
                //window actualwindowsubstr=AABAAB, size=6, maxCharFrequency=A=4, k=1
                //your most evident available changes are the B's, as they're the least frecuency char in the window.
                // This is the reason we need to calculate the maxCharFrequency, to make the distinction in the window of
                // what are we gonna change. But the B's they're 2
                //and you only have k=1, so youll have to take the left char of actualwindowsubstr (the substring inside the window),
                // until A or B is reduced
                //enough to form a valid window with at most k char changes, then you actaulize the maxSubstrLenght size with
                //maxSubstrLenght = Math.max(maxSubstrLenght, right-left+1);
                //remeber the substring inside the window is what is inside left and right in String s.

                //the condition > k is accomplished, so you dont have enough changes so you fall inside this while and
                //you'll need to reduce the window for the left until you get a valid substring
                counter[c - 'A']--;//this step is necessary to reduce the frequency of the char inside the window because
                // in the next step you will take it out of the
                //window
                left++;//take the char out by the left in string s

            }
            maxSubstrLenght = Math.max(maxSubstrLenght, right - left + 1);//actualize maxSubstrLenght
        }

    }

    //Abstract: La cadenás más larga de caracteres iguales que se pueda formar con k cambios de ese mismo
    //caracter
    //Efficacy: 10/10
    //Time Efficiency: T(n) = O(26*n^2) = O(n^2)
    //Space Efficiency: S(n) = O(c) si el alfabeto está acotado, como mayus y minus (52)
    //Tested: yes
    //Best Version?: Best for interviews
    //Example data to test:
    //Documentation Quality: 10/10
    //Trustable: yes
    public static void longestStringLenghtWithKChangesBRUTEFORCE(String s, int k) {

        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            Map<Character, Integer> freqs = new HashMap<>();
            for (int j = i; j < s.length(); j++) {
                freqs.put(s.charAt(j), freqs.getOrDefault(s.charAt(j), 0) + 1);
                int maxCharFreq = 0;//es forzoso reiniciarlo o se queda con basura anterior
                for (var tuple : freqs.entrySet()) {//esto no implica O(n^3), si es el alfabeto es max 26 veces
                    maxCharFreq = Math.max(maxCharFreq, tuple.getValue());
                }
                int windowSize = j - i + 1;//aguas, es right-left+1 no left-right+1
                if (windowSize - maxCharFreq == k) {
                    max = Math.max(max, windowSize);//actualiza siempre max para obtener la más grande
                }
            }
        }
        System.out.println("Max: " + max);
    }


    //***************** CORRECT ANSWER (BUT BRUTE FORCE)
    //Qualifications
    //Efficacy: 10/10
    //Efficiency: 6/10
    //Complexity: O(n^2) (two fors, in this case even if
    // they don't restars always from n, is always O(n^2)) ((n(n-1)(n-2)(n-...))/2 = (n^2)/2)
    //In change, for with while inside is amortized, beacuse right and left always advances to right
    public static void sunarraySumEqualsKBRUTEFORCEPractice1(int[] nums, int k) {

        //van a haber soluciones descartables pero simepre avanzas hasta adelante por lo que
        //en algun punto contemplaras todas las que son == k
        //por ejemplo, para nums=[1,2,3], k=3, contemplas:
        //primer for externo:
        // [1](1),[3](1+2)(count++),[6](1+2+3=6)
        //segundo for externo
        //[2](2), [5](2+3)
        //tercer for externo
        // [3](3)(count++)

        int count = 0, sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) count++;
            }
        }


    }

    //Abstract: Revisar en youtube
    public static void knapsack01(int[] wt, int[] val, int W) {


        int n = wt.length;
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= W; w++) {


                if (wt[i - 1] < w) {//cabe el peso del objeto i-1 en el peso actual w?

                    //Opcion 1: tomarlo, implica que al valor actual le sumamos el valor del resto que cabe en el peso actual - el peso del
                    // objeto actual o sea: actualVal + w-wt[i-1]
                    int include = val[i - 1] + dp[i - 1][w - wt[i - 1]];

                    //Opción 2, no tomarlo, es lo mismo que bajarlo o heredarlo de la fila de arriba
                    int exclude = dp[i - 1][w];

                    //optimizamos eligiendo el valor mayor
                    //aquí si es i y no i-1, porque nos referimos a actualizar el item actual no a referenciar de algún modo el anterior
                    dp[i][w] = Math.max(include, exclude);

                } else {//no cabe, bajamos (heredamos del i -1 objeto, o sea del objeto de la fila de arriba)
                    dp[w][i] = dp[i - 1][w];
                }
            }

//            int[] wt  = {1, 3, 4, 5};
//            int[] val = {1, 4, 5, 7};
//            int W = 7;
//
//            System.out.println("Valor máximo = " + knapsack(wt, val, W));

            System.out.println("Maximo valor posible para la mochila: " + dp[n][W]);


        }


    }

    //Abstract: Calcula la longitud de la subsecuencia NO CONTINUA entre dos strings
    public static void LongestCommonSubsequenceLenght(String A, String B) {

        int m = A.length();
        int n = B.length();

        int[][] dp = new int[m + 1][n + 1];//the dp table needs m+1 and n+1 because its all the rows with empty string and columns with empy string

        for (int i = 1; i <= m; i++) {

            char a = A.charAt(i - 1);
            for (int j = 1; j <= n; j++) {

                char b = B.charAt(j - 1);

                if (a == b) {

                    dp[i][j] = dp[i - 1][j - 1] + 1;//si coinciden los chars, ponemos p[i-1][j-1]+1, el -1 es porque usas los valores anteiriores de la subsecuencia
                    //para que no pierdas la subsecuencia, el +1, de eso se trata la DP de usar problemas resueltos anteriormente
                    //Correccion:
                    // Tomamos la mejor LCS de quitar ambos últimos chars (i-1, j-1)
                    // y sumamos 1 porque encontramos un nuevo carácter común.
                } else {

                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);//esto me explico la IA aunque no me quedó claro: si los chars no coinciden
                    //se calcula por ejemplo max(ABCD, CD)=2, dos chars que coinciden, se usan las cadenas que no están completas
                    //porque el algotimo aun no termina, entonces como se usan los subproblemas anteriores, se toman las cadenas completas
                    //ya que los indices representan en que posicion vamos de la cadena, por eso los indices en dp representan cadenas anteriores

                    //La IA me corrige con:
                    // Si los caracteres NO coinciden:
                    // dp[i][j] se obtiene del mejor subproblema entre:
                    //
                    // 1. dp[i][j-1] → ignorar el último carácter de B
                    // 2. dp[i-1][j] → ignorar el último carácter de A
                    //
                    // Estos representan las LCS anteriores ya calculadas.
                    // El DP funciona porque cada celda representa la LCS
                    // de los prefijos A[0..i-1] y B[0..j-1].
                }
            }

        }
        System.out.println("Max subsequence lenght: " + dp[m][n]);

        //valores para probar:
//        String A = "ABCBDAB";
//        String B = "BDCABA";
//
//        int len = lcsLength(A, B);
//        System.out.println("Longitud LCS = " + len);


    }

    //Abstract: Encontrar la longitud mayor de alguna subsecuencia que se incremente
    //Ejemplo: 3 1 8 2 5
    //longitud más larga de la subsecuencia que se incremente: 1->2->5 = 3
    //Complexity: O(n^2)
    //Trustable: YES
    public static int longestIncreasingSubsecuenceLIS(int[] nums) {

        int n = nums.length;
        int[] dp = new int[n];

        Arrays.fill(dp, 1);//toda subsecuencia de un solo elemento tiene longitud 1

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {//Si el numero del puntero interior j es menor que el exterior i
                    dp[i] = Math.max(dp[i], dp[j] + 1);//tomamos el valor mayor entre dp[i] y dp[j]+1
                    //el +1 es el nuevo nodo o numero agregado a la subsecuencia. Si no lo pones
                    //siempre sacarías una longitud -1 porque inicialmente dp[i]=1, si encuentras un numero
                    //nums[j] < nums[i] a ese numero hay que agregarle el nuevo elemento que se halló en j,
                    //por eso el dp[j]+1.
                    //en resumen cuenta uno más por cada numero mayor que vaya encontrando desde hacia atrás (j=0)
                    //hasta adelante (i), y asigna a dp[i] cuantos numeros menores encontró al valor contenido en nums[i], de esa
                    //forma se garantiza que la subsecuencua sea incremental y que en dp[i] siempre se almacenen
                    //la cantidad de numeros menores encontrados hacia atrás de i
                    //dp[i] es acumulativa y siempre guarda cuantas veces hacia atrás encontro un numero menor
                    //en orden
                }
            }
        }
        int max = 0;
        for (int v : dp) {
            max = Math.max(max, v);//toma el max del arreglo dp final
        }
        return max;

    }

    //Abstract: Practica 1 del algorimo anterior, es lo mismo, es completamente correcto quiza´s
    //con comentarios extras útiles
    public static int longestIncreasingSubsecuenceLISPractice1(int[] nums) {

        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);//toda subsecuencia de un  solo elemento tiene longitud 1. Este arreglo
        //gyarda la longitud de la lis mas larga hasta ese punto.

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {

                if (nums[j] < nums[i]) {//si hay un numero en i > j, implica que debemos agregar un nodo más
                    dp[i] = Math.max(dp[i], dp[j] + 1);//actualiza dp[i] con la maxima subsecuencia acumulada
                    //en dp[i] o dp[j] con el nodo extra +1
                    //el dp[i] en la comparacion contra dp[j]+1, es porque dp[j]+1 no siempre va a tener más
                    //nodos, dado que el arreglo nums[j] puede ser iterado muchas veces, algun dp[i] anterior
                    //podría contener una lis mas larga
                    //Pero es suficiente con que memorices que dp[i] = Math.max(dp[i], dp[j]+1), representa
                    //que si atras de i o sea j hay un numero más grande, agregas 1 a j lo comparas

                }
            }
        }

        //Obten la longitud más larga de la subsecuencia y regresala
        int max = 0;
        for (int v : dp) {
            max = Math.max(max, v);
        }
        return max;

    }

    //Abstract: El mismo algoritmo que el anterior pero con backtracking para reconstruir la subsecuencia
    //Complejidad: O(n^2)
    //Trustable: YES
    public static List<Integer> longestIncreasingSubsecuenceLISBacktrackingReconstruction(int[] nums) {

        int n = nums.length;
        int[] dp = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);

        int maxLen = 0;
        int lastIndex = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i] && dp[i] > dp[i] + 1) {//the second condition assures us to not take
                    //a shortest subsequence
                    dp[i] = dp[j] + 1;//we take the +1 element of the actual number
                    prev[i] = j;//we save the prev index of the actual route
                }
            }
            if (dp[i] > maxLen) {//we took always the maxLen of the route
                maxLen = dp[i];
                lastIndex = i;//and save the last index
            }
        }
        //Backtracking
        List<Integer> rebuildLIS = new ArrayList<>();
        while (lastIndex != -1) {//last index = -1 will mean the end of the subsecuence backwards
            rebuildLIS.add(nums[lastIndex]);//we start from the last index of the maxLen route
            lastIndex = prev[lastIndex];//we update last index with the prev value for that value and repeats
            //until we get the route al reves until we get to the root (-1)
        }
        Collections.reverse(rebuildLIS);//lo ponemos en orden porque estaba al revés
        return rebuildLIS;
    }

    //Abstract: LIS optimized to nlogn. Criptic and highly hard to explain.
    public static int lenghtOfLISNLogN(int[] nums) {

        int[] tails = new int[nums.length];
        int size = 0;

        for (int x : nums) {

            int l = 0, r = size;
            while (l < r) {

                int m = (l + r) / 2;
                if (tails[m] < x) l = m + 1;
                else r = m;
            }
            tails[l] = x;
            if (l == size) size++;

        }
        System.out.println("Size of nlogn LIS: " + size);
        return size;

    }


    //************************* GREEDY (avaro) *************************************************************
    //Confía (y demuestra) que tomar la mejor decisión local posible en cada paso lleva a la mejor
    //solución global, y que por supuesto estas decisiones locales no arruinan la solución global

    //Ejemplo: Dar cambio con la menor cantidad de monedas posibles
    //Tienes monedas de $1, $5, $10 y necesitamos dar cambio de $28.

    //Razonamos. El razonamiento en Greedy siempre es la clave. Ya que, si rzonamos bien tomaremos decisiones
    //locales correctas, que llevaran a la solución global correcta. En cambio, si razonamos mal sobre las
    //soluciones locales, llegaremos a una global incorrecta.

    //En este caso, nuestra condición es dar la menor cantidad de monedas posibles.
    //En este momento, razonamos que si siempre tomamos primero la moneda más grande, llegaremos a dar
    //la menor cantidad de monedas posibles. (Ya que la moneda más grande evita tomar muchas pequeñas)

    //Así que tomaríamos:
    //10+10+5+1+1+1=28
    //entonces, dimos 6 monedas. Ninguna otra combinación nos permite dar menos monedas. Así que las decisiones
    //locales fueron correctas (criterio de la moneda más grande), por lo tanto llegamos a la solución optima global
    //por lo tanto, greedy funciona para este caso.

    //**** CUÁNDO NO FUNCIONA
    //Tenemos monedas de: $1, $3, $4
    //Cambio a devolver: $6

    //Si seguimos usando el criterio de la moneda más grande, tendríamos:
    //4+4+1+1=6
    //habríamos tomado 4 monedas
    //SIN EMBARGO
    //3+3=6
    //habríamos tomado solo 2 monedas. El criterio de la moneda más grande no funciona aqui
    //ya que hay una combinacion d emondas más pequeñas que permite usar menos monedas

    //AUNQUE:
    //Si cambiásemos el enfoque, por ejemplo siempre tomar la moneda intermedia, luego la más chica y luego
    //la más grande, greedy también funcionaria en este ultimo caso ya que las decisiones locales también
    //llevarían a la solución optima global
    //Ejemplo:
    //3+3=6 (dos intermedias, 0 menores, 0 mayores, igual se cumple el criterio de la menor cantidad de monedas
    //posibles)
    //BAJO ESTE ENFOQUE; A PESAR DE QUE ES EL MISMO ALGORITMO QUE PARECÍA NO COMPATIBLE CON GREEDY
    //AHORA GREEDY SÍ FUNCIONA. TO.DO DEPENDE DEL RAZONAMIENTO QUE NOS LLEVARÁ A TOMAR EL CRITERIO CORRECTO O NO
    //Y DETERMINARÁ SI GREEDY ES APLICABLE.


    //Abstract: Algorimo Greedy: cambio mínimo
    //Ojo: Este solo funciona bajo el criterio de ir tomando la moneda más grande primero
    //Para el caso, monedas: $1, $5, $10, $25, y cambio $28 funciona perfecto, para otros casos
    //puede que no

    //QUALIFICATIONS:
    //Efficacy: 10/10 (only for this specific case)
    //Time Efficiency:
    //Space Efficiency:
    //Complexity:
    //Made by: Me and AI
    //Tested: Yes
    //Trustable: Yes
    public static List<Integer> greedyCoinChangeP1(int[] coins, int amount) {
        Arrays.sort(coins);//orden ascendente
        List<Integer> result = new ArrayList<>();

        for (int i = coins.length - 1; i >= 0; i--) {
            while (amount >= coins[i]) {//siempre y cuando la moneda en coins[i] quepa en amount
                amount -= coins[i];//vamos restando la más grande que esta al final (i) porque ordenamos en´

                //orden ascendente. Por eso vamos al revés ya que la más grande está al final.
                result.add(coins[i]);
            }
        }
        if (amount != 0) {
            throw new IllegalArgumentException("No se puede dar cambio exacto");
        }
        System.out.println("Result: " + result);
        return result;
    }

    //******************************************************************************************************
    //***************************** SEARCHING ALGORITHMS ***********************************************

    //BINARY SEARCH ORDERED ARRAY
    //ABSTRACT: Búsqueda binaria de un entero en un arreglo.Regresa el indice del target, no el target.
    //CONDITIONS: Sin funciones de librería (Arrays.sort())
    //MUST: Estar ordenado para que la busqueda binaria funcione.
    //COMPLEXITY:
    //O(log(n)): en cada interación se reduce el espacio de búsqueda a la mitad. Dado que se divide a la mitad:
    //n/2, n/4, n/(2^k), n/(2^k)=1, n=2^k, k=log(base 2)(n) = O(log(n)). Recuerda que la complejidad
    //temporal es cuantas veces se ejecuta el algoritmo.
    //El 1 en esta ecuación exponencial viene de que buscamos una sola solucion básica, no > | < 1, sería
    //una inecuación. Por la experiencia en la mayoría de casos es uno, ya que siempre buscamos que converja
    //a una solución.
    //THETA(log(n)): es muy parecido a el caso O().
    //OMEGA(1): el primer numero a buscar es el target
    //SPACE: O(3) = O(1) = O(c), ya que solo se usan 3 punteros. nums[] no cuenta, en calculo de espacio
    //solo cuenta la memoria que usas dentro del diseño de tu algoritmo, nunca el input, porque el input
    //puede variar, pero el diseño del algoritmo es el que determina la carga en memoria.
    //TRUSTABLE: YES
    //MADE BY: COMBINATED
    //FINAL QUALIFICATION: 10/10
    //GRAPHICAL INFO NEEDED: NO (YES!)

    public static int binarySearchOrdered(int[] nums, int target) {

        int left = 0;//start the interval at zero
        int right = nums.length - 1;//and at the end as limits

        while (left <= right) {//left > right the interval is closed and there are no more elements to look

            //el mid se calcula así, porque hay que incluir la distancia desde left
            //imagina que tenemos indices: left=4, right=9, y en el arreglo los INDICES 4,5,6,7,8,9
            //si solo hiciésemos mid = (right - left)/2 = (9-4)/2=2
            //tendriamos mid=2, ese índice ni siquiera está en el intervalo de indices valido [4,9]
            //Por eso estaría mal.

            //En cambio, si le sumamos left:
            //mid = 4 + (9-4)/2 = 6, ese índice si sería el medio inmediato y correcto.
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {//Caso base, ya encontramos target
                System.out.println("Index Found: " + mid);
                return mid;
            } else if (nums[mid] < target) left = mid + 1;//si el numero en la mitad es < que el target
                //es lógico que los anteriores son menores porque está ordenado. Se descarta esa mitad.

            else right = mid - 1;//esta es la misma lógica pero al revés, si el numero a la mitad
            // es > que el target, la mitad derecha se descarta por estar ordenados.

        }
        System.out.println("Index Not found.");
        return -1;

    }

    //Abstract: same algorithm than before but there could be repeated targets, so we want to find the
    //first occurrence
    //The strategy is basically the same, but instead of immediately return the result we keep still
    //moving to the left until reach the first element, and we save the index in the same variable mid
    //Complexity:
    //O(logn)
    //THETA(logn)
    //OMEGA(logn)//Porque siempre vamos a recorrer to:do el arreglo, ya no es solo encontrarlo a la primera
    //Space:
    //O(1)
    //TRUSTABLE: YES
    //MADE BY: ME (MOSTLY)
    //QUALIFICATIONS: 10/10
    public static int binarySearchOrderedFistOccurrence(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int result = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                result = mid;//save the result
                right = mid - 1;//keep moving to left
            } else if (nums[mid] > target) left = mid - 1;
            else right = mid - 1;

        }

        return result;

    }

    //Abstract: same algorithm than before, here could be also repeated targets, so we want to find the
    //LAST occurrence this time
    //The strategy is basically the same, but instead of immediately return the result we keep still
    //moving to the right until reach the last element, and we save the index in the same variable mid
    //Complexity:
    //O(logn)
    //THETA(logn)
    //OMEGA(logn)//Porque siempre vamos a recorrer to:do el arreglo, ya no es solo encontrarlo a la primera
    //Space:
    //O(1)
    //TRUSTABLE: YES
    //MADE BY: ME (ALL)
    //QUALIFICATIONS: 10/10
    public static int binarySearchOrderedLastOccurrence(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                result = mid;//Recuerda que regresamos el indice no el target
                right = mid + 1;
            } else if (nums[mid] > target) right = mid - 1;//we inverted
            else left = mid + 1;//this conditionals but is the same
        }
        return result;
    }

    //Abstract: Encuentra el límite más bajo o igual en el arreglo con respecto al target
    //es decir, si target es x, limite mas bajo es el número c más a la izquierda tal que c>=x
    //Complexity:
    //O(log(n))
    //THETA(log(n))
    //OMEGA(log(n))
    //TRUSTABLE: YES
    //MADE BY: COMBINATED
    //QUALIFICATIONS: 10/10
    public static int binarySearchOrderedLowerBound(int[] nums, int target) {

        int left = 0;
        int right = nums.length;//right es exclusivo

        while (left < right) {//this could be <= but right must be right = nums.length - 1;

            int mid = left + (right - left) / 2;//we divide again and again
            if (nums[mid] >= target) right = mid;//we discard all the right half if we have a candidate
            else left = mid + 1;//in some point, left will advance enoght to find the lower bound, and
            //finish the while

        }
        return left;//return the lower bound

    }

    //Abstract: Encuentra el límite más alto (solo el más alto inmediato) en el arreglo con respecto al target
    //es decir, si target es x, limite mas alto es el número c más a la izquierda tal que c>x
    //Complexity:
    //O(log(n))
    //THETA(log(n))
    //OMEGA(log(n))
    //TRUSTABLE: YES
    //MADE BY: COMBINATED
    //QUALIFICATIONS: 10/10
    //COMPREHENSION: 9/10
    //The lower/upper bound algorithms are the same except for the operator in the first if ( >= or > )
    public static int binarySearchOrderedUpperBound(int[] nums, int target) {

        int left = 0;
        int right = nums.length;

        while (left < right) {

            int mid = left + (right - left) / 2;
            if (nums[mid] > target) right = mid; //same but we look strictly for the last number > target
            else left = mid + 1;//same, we move left to the right, in some point at the worst case
            //we will have mid exactly at the next position than left, only a interval of two numbers,
            //we will increase left to one to intercept mid so we have the correct result, then return left again

        }
        return left;

    }


    //*********************************** SORTING ALGORITHMS **********************************************

    //Abstract: Insertion Sort
    //COMPLEXITY:
    //T(n) = O(n^2) //Completamente desordenado
    //T(n) = THETA(n^2) // Caso promedio
    //T(n) = OMEGA(n) //Arreglo ya ordenado
    //Espacio:
    //S(n) = O(1), no usa variables dependientes de n, solo auxiliares, i, j, key.


    // Ejemplo:
    //[3,5,7,2], i=3, key=2, j=2, al tomar key=2 lo dejamos conceptualmente fuera del arreglo, queda
    //un hueco [3,3,5,7,_]
    //se va desarrollando:
    //[3,5,7,7], [3,5,5,7], [3,3,5,7], insertamos key: [2,3,5,7]

    public static void insertionSort(int[] nums) {

        int n = nums.length;
        for (int i = 1; i < n; i++) {//empezamos desde 1, ya que el primer objeto por definiciój siempre
            //está ordenado

            int key = nums[i]; //key es el elemento que queremos insertar correctamente. Imaginemos que es el
            //último, key se guarda para dejar un hueco conceptual que te permitira dulicar valores en *)
            //No necesariamente es el ultimo, empieza por el 1, ya que i ira aumentando y en el while iremos
            //ordenando de derecha a izquierda.

            int j = i - 1;//j sería el elemento anterior

            while (j >= 0 && nums[j] > key) {//j no puede salirse por la izquierda y mientras j sea mayor que
                //la key

                //*)
                //desplaza el contenido de j a la derecha
                nums[j + 1] = nums[j];
                j--;//reduce j, repite en el siguiente bucle y sigue desplazando el contenido de j
                // a la derecha si es mayor
                //que key, reduce de nuevo y otra vez bucle
            }
            nums[j + 1] = key;//cuando salgas del while, j= -1 y entonces el ultimo numero se inserta en j=0,
            //o en el punto donde nums[j] <= key

        }
        System.out.println("Sorted Array: " + Arrays.toString(nums));//Forma correcta de imprimir un array

    }

    //**************** CORRECT ANSWER FOR DFS
    //Abstract: Depth First Search o Búsqueda en profundidad (dfs) para imprimir todas las subsecuencias
    //de una string
    //al ser esta una funcion recursiva que depende de tomar o no tomar el caracter, se genera un arbol
    //binario

    //EXPLICACIÓN:

    /*
    Para la cadena "ABC":
    Subsecuencias (todas):

    ""
    "A"
    "B"
    "C"
    "AB"
    "AC"
    "BC"
    "ABC"


    Regla única:

    se mantiene el orden

    se puede omitir cualquier carácter

    no importa que no sean contiguos

    ->Idea central del algoritmo (la clave)

    Para cada carácter, solo hay dos decisiones posibles:

    Tomarlo

    No tomarlo

    Eso genera un árbol binario.

    ------> Árbol binario en TEXTO (ejemplo "ABC")

    Representación completa:

                                  ""
                     /                             \
                   ""                               "A"
              /           \                    /           \
            ""             "B"               "A"            "AB"
         /      \       /        \         /       \       /        \
       ""       "C"    "B"       "BC"     "A"      "AC"   "AB"      "ABC"


    Cada nivel corresponde a un carácter:

    Nivel	Carácter
    0	A
    1	B
    2	C

    En cada nodo:

    izquierda → no tomo

    derecha → tomo
     */

    //COMPLEXITY:
    //T(n) = O(n*2^n)
    //S(n) = O(n)
    //TRUSTABLE: YES
    //QUALIFICATIONS: 10/10
    //TESTED: YES

    //se prueba con: dfs("string", 0, "");
    public static void dfs(String s, int index, String current) {

        //caso base
        if (index == s.length()) {//llegas hasta el fondo, el indice alcanzó el final de la cadena.
            System.out.println("current: " + current);
            return;
        }
        //no tomar el caracter actual. El index más uno es porque en la siguiente llamada de dfs tienes que
        //avanzar un caracter o nunca avanzarías hacia la siguiente subsecuencia. Current es la
        //subsecuencia construida actualmente
        dfs(s, index + 1, current);

        //tomar el caracter actual, avanzas y se lo agregas a current.
        dfs(s, index + 1, current + s.charAt(index));

    }

    //Abstract: find two numbers in an array that nums that sums target
    //LEET CODE ALGORITHM
    //QUALIFICATIONS
    //EFFICACY: 100%
    //Complexity=T(n)=O(n^2)
    //Space = S(n)=O(n^2)
    //Trustable: Yes
    public static int[] twoSums(int[] nums, int target) {

        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int first = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                int second = nums[j];
                if (first + second == target) {
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }

    //Abstract: Given two simple linked lists, invert each one, sum each number, invert the result and save
    //it in a new linked list.
    /*Example:
    Input: l1 = [2,4,3], l2 = [5,6,4]
    Then reverse them, then add it, then the
    output will be: [7,0,8], so create a new linked list with 7->0->8 and that's the result.
    Explanation: l1: 2->4->3, l2: 4->6->5. So: 3->4->2 plus 5->6->4 = 8->0->7.
     */
    //Efficacy: 100%
    //Efficiency:
    //T(n)=O(n)
    //S(n)=O(n)
    //Made by: ME
    //Trustable: YES
    //1->2->3 ... 321
    //2->3->4 ... 432
    //res: 7->5->3
    public static ListNode reconstructReverseAndSumTwoLinkedLists(ListNode l1, ListNode l2) {

        simplelinkedListPrinter(l1, 3);
        simplelinkedListPrinter(l1, 4);
        ListNode counterPointer1;
        ListNode counterPointer2;
        ListNode l1Pointer;
        ListNode l2Pointer;
        counterPointer1 = l1;
        counterPointer2 = l2;
        int size = 0;
        int size2 = 0;
        while (counterPointer1 != null) {//here counterPointer could be null so it stops
            size++;
            counterPointer1 = counterPointer1.next;
        }
        while (counterPointer2 != null) {
            size2++;
            counterPointer2 = counterPointer2.next;
        }
        System.out.println("*****l1 size: " + size);
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        l1Pointer = l1;
        l2Pointer = l2;
        while (l1Pointer != null) {
            a.append(l1Pointer.val);
            l1Pointer = l1Pointer.next;
        }
        while (l2Pointer != null) {
            b.append(l2Pointer.val);
            l2Pointer = l2Pointer.next;
        }
        String s1 = a.reverse().toString();
        String s2 = b.reverse().toString();
        System.out.println("Reversed numbers: ");
        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2);
        int holder1 = Integer.parseInt(s1);
        int holder2 = Integer.parseInt(s2);
        int res = holder1 + holder2;
        System.out.println("*****Result: " + res);

        String holder3 = String.valueOf(res);
        StringBuilder c = new StringBuilder(holder3);
        String reversedRes = c.reverse().toString();
        System.out.println("Reversed res: " + reversedRes);
        int resSize = reversedRes.length();

        //size=3, size-1=2
        //1    2    3   size
        //0    1    2   index
        //1 -> 2 -> 3
        ListNode[] l3 = new ListNode[resSize];
        for (int i = 0; i < resSize; i++)
            l3[i] = new ListNode();
        for (int i = 0; i < resSize; i++) {
            l3[i].val = Character.getNumericValue(reversedRes.charAt(i));
            System.out.println("reversedRes.charAt(i): " + reversedRes.charAt(i));
            System.out.println("Filled: " + l3[i].val);
        }
        for (int i = 0; i < resSize - 1; i++) {
            l3[i].next = l3[i + 1];
        }
        l3[resSize - 1].next = null;
        simplelinkedListPrinter(l3[0], 7);
        return l3[0];
    }

    //Abstract: shortest Substring in s1 ContainingAllChars of s2
    //Efficacy: 100%
    //Time Efficiency: O(n)
    //Space Efficiency: O(c) (ascii 128), aunque for sea n, el mapa para este caso no pasa de 26
    //mayus
    //Pattern: sliding window
    //Tested: yes
    //Difficulty: A+
    //Best Version?: For interviews: yes, but difficult For Optimization: yes
    //Example data to test: ADOBECODEBANC, ABC
    //Output: BANC
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations:
    //read comments
    //En este algoritmo aparte de la condición de invalidez de la ventana administramos
    //otra variable llamada formed, que es los caracteres validos de s2 ya existentes en window
    public static String shortestSubstringContainingAllChars(String s1, String s2){

        int formed=0;
        int required=s2.length();
        int minLen = Integer.MAX_VALUE;
        int minStart=0;
        int left=0;
        Map<Character, Integer> need = new HashMap<>();
        for(char c: s2.toCharArray()){
            need.put(c, need.getOrDefault(c,0)+1);
        }
        Map<Character, Integer> window = new HashMap<>();
        for(int right=0;right<s1.length();right++){
            char c = s1.charAt(right);
            window.put(c, window.getOrDefault(c,0)+1);//Para alfabetos acotados
            //como ascii la memoria de este mapa O(c)
            //El intValue es autounboxing porque convierte Integer a int, aunque es innecesario
            //porque al ser contexto numérico el autounboxing se hace solo. Además, usar
            //equals() u Objects.equals(,). Si hay posibilidad de null en el segundo caso es
            //mejor.
            //Si el caracter existe en need es relevante, aquí solo nos importan los
            //relevantes, y el valor en need para ese char es el mismo que en la window
            //actual, eso forma un caracter válido.
            if(need.containsKey(c) && need.get(c).intValue() == window.get(c).intValue())
                formed++;
            while(formed==required){//while porque pueden haber varios que sacar a la izquierda
                int len = right-left+1;//como es ventana valida extraemos el tamaño
                if(len<minLen){//si el tamaño de la ventana actual es menor que la anterior
                    //actualizamos minLen que es la longitud minima actual
                    // y minstart que es el inicio de la ventana minima actual a left
                    minLen=len;
                    minStart = left;
                }
                char l = s1.charAt(left);
                window.put(l, window.get(l)-1);//sacamos el caracter de la izquierda
                //como explicamos arriba, si es relevante y lo sacamos tenemos formado
                //uno menos que es relevante, así que le hacemos -- al contador formed.

                //El siguiente remove es seguro siempre porque primero se agrega el caracter
                //pero ojo, si en algún algoritmo llamas el get con un caracter removido
                //te va a dar NPE, hay que tener cuidado con eso.
                //En este caso es ventajoso porque remueves memoria con esa instrucción
                //también. Además el uso de getOrDefault hace siempre seguro un get.
                if(window.get(l) == 0) window.remove(l);
                //si es relevante      y   el valor del de la ventana es menor que el need
                //(es decir ya no lo tiene, tienes un formed menos, hacemos formed--)
                if(need.containsKey(l) && (window.getOrDefault(l,0) < need.get(l)))
                    formed--;
                left++;//siempre al sacar avanzamos left.
            }

        }

        //Si minLen sigue estando en MAX_VALUE, no encontró una ventana valida con los
        //caracteres validos, entonces regresamos string null. Si sí hay ventana válida
        //regresamos el substring que inicia en en el minStart que es el inicio de la ventana
        //válida más chica posible, menos el minLen que es la longitud mínima encontrada
        //Asi si tenemos ADOBECODEBANC, y ABC, la ventana mínima es BANC,
        // o sea substring(9, 9+4) = s.substring(9, 13)= BANC
        // Inicio    Fin
        return minLen == Integer.MAX_VALUE ? "" : s1.substring(minStart, minStart+minLen);
    }

    //Abstract: findAllPalindrome n^3 time complexity
    //Efficacy: 100%
    //Time Efficiency: O(n^3)
    //Space Efficiency: O(n^3), you save aprox all possible strings in memory, example
    //s=ABCDE
    //substrings possible:
    //A, AB, ABC, ABCD, ABCDE = 5+4+3+2+1 = n + (n-1) + (n-2)+...+2+1 = n(n-1)/2 =n^2
    //so we have n^2 strings of size n, = O(n^3)
    //Pattern: bruteforce
    //Tested: yes
    //Difficulty: A
    //Best Version?: For interviews: maybe  For Optimization: no
    //Example data to test: asjanitalavalatinapwppplaacbca
    //Output:
    /*
    a
s
j
a
anitalavalatina
n
nitalavalatin
i
italavalati
t
talavalat
a
ala
alavala
l
laval
a
ava
v
a
ala
l
a
t
i
n
a
p
pwp
w
p
pp
ppp
p
pp
p
l
a
aa
a
acbca
c
cbc
b
c
a
     */
    //Documentation Quality: 100%
    //Trustable: yes
    //Additional data or observations: Expensive, if you save the indexes only or count palindroms
    //only you reduce time to n^2. But
    public static void findAllPalindromeN3(String s){
        int maxLen=0;
        List<String> prospects = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String prospect = s.substring(i,j+1);
                if(isPalindrome(prospect))
                    prospects.add(prospect);
            }

        }
        for(String p : prospects)
            System.out.println(p);

    }

    public static boolean isPalindromeP1(String prospect){
        int left=0, right=prospect.length()-1;
        while(left<right){
            if(prospect.charAt(left) != prospect.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void kadaneReducedP1(int[] nums){
        int max=nums[0];
        int currentSum=nums[0];
        for(int i=0;i<nums.length;i++){
            currentSum = Math.max(nums[i], currentSum+nums[i]);
            max = Math.max(max, currentSum);
        }
        System.out.println("max: "+max);
    }

    public static void fibonacciP1(int n){
        if(n < 1) return;
        if(n==1){
            System.out.println("0.");
            return;
        }
        if (n == 2) {
            System.out.println("0, 1.");
            return;
        }
        System.out.print("0, 1, ");

        ///0 1 1 2 3 5 8
        int prev=0;
        int actual=1;
        int next=0;
        for(int i=2;i<n;i++){
            next=actual+prev;
            prev=actual;
            actual=next;
            System.out.print(next+", ");
        }
    }

}







































