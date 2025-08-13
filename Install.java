class Install{
    void show(){
        String s="Please wait while the system install HAND CRICKET on your computer.";
        String p1[]={"core.u","engine.u","FMODaudio.u","visual.u"};
        String p2[]={"paul.dll","unicows.dll","binkwin32.dll","cudart.dll","cufft.dll"};
        String p3[]={"pc0.arc","pc0.tab","pc1.arc","pc1.tab","pc2.arc","pc2.tab","pc3.arc","pc3.tab","pc4.arc","pc4.tab"};
        int i=0;
        for(i=1;i<=4;i++){
            System.out.print(s);
            for(int a=1;a<=999;a++)
                for(int b=1;b<=999;b++)
                    for (int c=1;c<=999;c++)
                        for(int d=1;d<=2;d++){}
            s=s+".";
            System.out.print("\b");
            System.out.print("\f");
        }
        System.out.println(s);
        System.out.println("Unpacking package 1");
        for(i=0;i<p1.length;i++){
            for(int a=1;a<=999;a++)
                for(int b=1;b<=999;b++)
                    for (int c=1;c<=9;c++)
                        for(int d=1;d<=2;d++){}
            System.out.println("\t"+p1[i]);
        }
        System.out.println("Unpacking package 2");
        for(i=0;i<p2.length;i++){
            for(int a=1;a<=999;a++)
                for(int b=1;b<=999;b++)
                    for (int c=1;c<=99;c++)
                        for(int d=1;d<=2;d++){}
            System.out.println("\t"+p2[i]);
        }
        System.out.println("Unpacking package 3");
        for(i=0;i<p3.length;i++){
            for(int a=1;a<=999;a++)
                for(int b=1;b<=999;b++)
                    for (int c=1;c<=999;c++)
                        for(int d=1;d<=2;d++){}
            System.out.println("\t"+p3[i]);
        }
        System.out.print("\b");
        System.out.print("\f");
        int stop[]=new int[6];
        for(i=0;i<6;i++){
            stop[i]=(int)((Math.random()*10)+(Math.random()*100));
        }
        for(i=1;i<=100;i++){
            System.out.println(s);
            System.out.println("Installing HAND CRICKET on your computer "+i+"%");
            for(int a=1;a<=999;a++)
                for(int b=1;b<=999;b++)
                    for (int c=1;c<=99;c++){
                        if((i==stop[0])||(i==stop[1])||(i==stop[2])||(i==stop[3])||(i==stop[4])||(i==stop[5])||(i==99))
                            for(int d=1;d<=20;d++){}
                    }
            System.out.print("\b");
            System.out.print("\f");
        }
        System.out.println(s);
        System.out.println();
        System.out.println("Installing DirectX on your computer");
        System.out.println();
        for(int a=1;a<=999;a++)
            for(int b=1;b<=999;b++)
                for (int c=1;c<=150;c++){}
        int x=(int)(Math.random()*10);
        x=x%2;
        System.out.print("\b");
        System.out.print("\f");
        System.out.println(s);
        System.out.println("Checking for current DirectX version and updating accordingly");
        for(int a=1;a<=999;a++)
            for(int b=1;b<=999;b++)
                for (int c=1;c<=999;c++)
                    for (int d=1;c<=999;c++){}
        x=5;
        if(x==1){
            System.out.println("Your computer is running the latest version of DirectX");
            for(int a=1;a<=999;a++)
                for(int b=1;b<=999;b++)
                    for (int c=1;c<=999;c++)
                        for (int d=1;c<=999;c++){}
        }
        else{
            System.out.print("\b");
            System.out.print("\f");
            for(i=1;i<=100;i++){
                System.out.println(s);
                System.out.println("Checking for current DirectX version and updating accordingly");
                System.out.println("Installing DirectX "+i+"%");
                for(int a=1;a<=999;a++)
                    for(int b=1;b<=999;b++)
                        for (int c=1;c<=99;c++){}
                System.out.print("\b");
                System.out.print("\f");
            }
           }
        System.out.print("\b");
        System.out.print("\f");
        System.out.println("HAND CRICKET was successfully installed on your computer");
    }
  }
