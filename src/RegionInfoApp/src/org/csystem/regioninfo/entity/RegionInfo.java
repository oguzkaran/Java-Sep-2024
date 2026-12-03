package org.csystem.regioninfo.entity;

public class RegionInfo {
    private long m_id;
    private String m_title;
    private String m_summary;
    private double m_latitude;
    private double m_longitude;
    private String m_url;
    private String m_imageUrl;

    public RegionInfo(long id, String title, String summary, double latitude, double longitude, String url, String imageUrl)
    {
        m_id = id;
        m_title = title;
        m_summary = summary;
        m_latitude = latitude;
        m_longitude = longitude;
        m_url = url;
        m_imageUrl = imageUrl;
    }

    public RegionInfo(String title, String summary, double latitude, double longitude, String url, String imageUrl)
    {
        this(0, title, summary, latitude, longitude, url, imageUrl);
    }

    public long getId()
    {
        return m_id;
    }

    public void setId(long id)
    {
        m_id = id;
    }

    public String getTitle()
    {
        return m_title;
    }

    public void setTitle(String title)
    {
        m_title = title;
    }

    public String getSummary()
    {
        return m_summary;
    }

    public void setSummary(String summary)
    {
        m_summary = summary;
    }

    public double getLatitude()
    {
        return m_latitude;
    }

    public void setLatitude(double latitude)
    {
        m_latitude = latitude;
    }

    public double getLongitude()
    {
        return m_longitude;
    }

    public void setLongitude(double longitude)
    {
        m_longitude = longitude;
    }

    public String getUrl()
    {
        return m_url;
    }

    public void setUrl(String url)
    {
        m_url = url;
    }

    public String getImageUrl()
    {
        return m_imageUrl;
    }

    public void setImageUrl(String imageUrl)
    {
        m_imageUrl = imageUrl;
    }

    //...

    public String toString()
    {
        return "[%d]%s:(%f, %f)".formatted(m_id, m_title, m_latitude, m_longitude);
    }
}
