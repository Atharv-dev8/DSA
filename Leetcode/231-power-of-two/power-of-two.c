bool isPowerOfTwo(int n) 
{
    double iCount = 1;

    while(iCount<n)
    {
        iCount = iCount*2;
    }
    if(iCount==n)
    {
        return true;
    }
    else
    {
        return false;
    }
    
}