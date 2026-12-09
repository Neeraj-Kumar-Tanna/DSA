class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
      int sLen = s.length() , subLen = sub.length() , mlen = mappings.length;
      // System.out.println("slen : " + sLen + " subLen : " +subLen);

      boolean[][] have = new boolean[128][128];
      for(int i = 0 ; i < mlen ; i++){
        int ch = mappings[i][0];
        int val = mappings[i][1];
        have[ch][val] = true;
      }

      // List<List<Character>> li = new ArrayList<>();

      // for(int i = 0 ; i < 128 ; i++){
      //   li.add(new ArrayList<>());
      //   // System.out.println(li.get(i).get(0));
      // }

      // for(int i = 0 ; i< mlen ; i++){
      //   int ch = mappings[i][0];
      //   char val = mappings[i][1];
      //   li.get(ch).add(val);
      // }

      for(int i = 0 ; i <= sLen-subLen ;i++){
        int ptr = 0;
        // System.out.println("--------");
        for(int j = i ; j < i+subLen ; j++){
          char req = s.charAt(j);
          char curr = sub.charAt(ptr);
          if(req == curr){
            ptr++;
            continue;
          }

          if(have[curr][req]){
            ptr++;
          }
          else {
            break;
          }

          // boolean has = false;

          // for(int k = 0 ; k < li.get(curr).size() ; k++){
          //   if(li.get(curr).get(k) == req){
          //     ptr++;
          //     has = true;
          //     break;
          //   }
          // }

          // if(!has){
          //   break;
          // }
        }

        // System.out.println(ptr);

        if(ptr == subLen) return true;
      }

      

      return false;













      // int sLen = s.length() , subLen = sub.length() , mlen = mappings.length;

      // Arrays.sort(mappings , (a , b)->{
      //   if(a[0] > b[0]) return 1;
      //   else if(a[0] < b[0]) return -1;
      //   return 0;
      // });

      // List<List<Character>> li = new ArrayList<>();

      // // for(int i = 0 ; i < mappings.length ; i++){
      // //   System.out.println(mappings[i][0] + " : "+mappings[i][1]);
      // // }

      // int st = 0 , end = sLen;

      // for(int i = 0 ; i < sLen-subLen ; i++){
      //   int ptr = 0;
      //   // System.out.println("--------");
      //   for(int j = i ; j < i+subLen ; j++){
      //     char req = s.charAt(j);
      //     char curr = sub.charAt(ptr);
      //     if(req == curr){
      //       ptr++;
      //       continue;
      //     }

      //     int ind = bs(mappings , curr);
      //     boolean has = false;
          
      //     while(ind < mlen && mappings[ind][0] == curr){
      //       if(mappings[ind][1] == req){
      //         ptr++;
      //         has = true;
      //         break;
      //       }
      //     }

      //     if(!has){
      //       break;
      //     }
      //     // System.out.println("req: "+req+" ind : "+ ind);
      //   }

      //   if(ptr == subLen) return true;
      // }

      // return false;
    }

    private int bs(char[][] arr , char ch){
      int low = 0 , high = arr.length-1;
      while(low <= high){
        int mid = (low+high)/2;
        if(arr[mid][0] == ch){
          high = mid-1;
        }
        else if(arr[mid][0] > ch){
          high = mid-1;
        }
        else{
          low = mid+1;
        }

      }
      return low;
    }
}