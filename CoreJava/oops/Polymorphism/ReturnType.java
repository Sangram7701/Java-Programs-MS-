class ReturnType
{
	static void show(char x)
	{
		System.out.println("no return");
	}
	static int show(int z)
	{
		System.out.println("with return type");
		return z;
	}
	public static void main(String... s)
	{
		show('a');
		show(200);
		int a=show(10);
		System.out.println(a);
	}
}





/*w Explanation

Program Execution Start

JVM सबसे पहले main() method execute करना शुरू करता है।

Line: show('a');

'a' एक char value है, इसलिए show(char x) method call होगा।

Control जाता है:

static void show(char x)
{
    System.out.println("no return");
}


यह "no return" print करता है।

क्यूंकि method का return type void है, control सीधे main में वापस आ जाता है।

Output till now:

no return


Line: show(200);

200 एक int है, इसलिए show(int z) method call होगा।

Control जाता है:

static int show(int z)
{
    System.out.println("with return type");
    return z;
}


यह "with return type" print करता है।

Method return करता है 200, लेकिन main में return value को store नहीं किया गया, इसलिए value ignore हो जाती है।

Output till now:

no return
with return type


Line: int a = show(10);

फिर से 10 एक int है, इसलिए show(int z) call होगा।

यह "with return type" print करता है और return करता है 10।

यह 10 variable a में store हो जाता है।

Output till now:

no return
with return type
with return type


Line: System.out.println(a);

यह a की value print करता है, यानी 10।

Final Output
no return
with return type
with return type
10


💡 Key Points Learned

Java method overloading: show(char) और show(int) अलग-अलग methods हैं क्योंकि उनके parameter types अलग हैं।

Return type overloading के लिए parameter list अलग होना जरूरी है।

void method value return नहीं करता, int method integer return करता है।

अगर तुम चाहो तो मैं इसका memory diagram + call stack flow भी बना सकता हूँ ताकि तुम्हें और अच्छे से समझ आए कि control कैसे घूम रहा है।
क्या मैं बना दूँ?

You said:
hinglish me'
ChatGPT said:

ठीक Sangram, मैं तुम्हें Hinglish में step-by-step explain करता हूँ ये ReturnType program कैसे execute हो रहा है।

Code Recap
class ReturnType
{
    static void show(char x)
    {
        System.out.println("no return");
    }
    static int show(int z)
    {
        System.out.println("with return type");
        return z;
    }
    public static void main(String... s)
    {
        show('a');
        show(200);
        int a = show(10);
        System.out.println(a);
    }
}

Flow Samjho

Program Start

JVM main() method se execution start karega।

Line: show('a');

'a' ek char value hai → Java compiler show(char x) wale method ko call karega।

Method ke andar "no return" print hota hai.

Return type void hai → koi value return nahi hoti, bas wapas main me aa jata hai।

Output ab tak:

no return


Line: show(200);

200 ek int value hai → is baar show(int z) method call hoga।

Ye "with return type" print karega.

Return karega 200, lekin humne store nahi kiya → value ignore ho gayi।

Output ab tak:

no return
with return type


Line: int a = show(10);

10 bhi int hai → phir se show(int z) call hoga।

"with return type" print karega.

Return karega 10 → is baar humne a variable me store kar liya।

Output ab tak:

no return
with return type
with return type


Line: System.out.println(a);

a me 10 pada hai, so ye print karega 10।

Final Output
no return
with return type
with return type
10


💡 Samajhne layak baatein

Method overloading hoti hai kyunki parameter types alag hai (char vs int)

Return type alag ho sakta hai, lekin overloading ke liye parameters ka difference hona zaruri hai।

void value return nahi karta, lekin int method me return statement hota hai।    */