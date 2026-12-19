package demo;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

@Test
public void testCase01() {

    Wrappers wrapper = new Wrappers(driver);

    driver.get("https://www.youtube.com");

    SoftAssert softAssert = new SoftAssert();

    softAssert.assertEquals(
        driver.getCurrentUrl(),
        "https://www.youtube.com/",
        "YouTube URL is incorrect"
    );

    By aboutButton = By.xpath("//a[contains(@href,'/about')]");

    wrapper.scrollToElement(aboutButton);

    wrapper.click(aboutButton);

    By aboutMessage = By.tagName("body");

    String message = wrapper.getText(aboutMessage);

    System.out.println(message);

    softAssert.assertAll();
}


// @Test
// public void testCase02() {
//     Wrappers wrapper = new Wrappers(driver);
//     SoftAssert softAssert = new SoftAssert();

//     // Open Films / Movies tab
//     // Open YouTube homepage
// driver.get("https://www.youtube.com");
// java.util.List<WebElement> links =
//     driver.findElements(By.tagName("a"));

// for (WebElement link : links) {
//     String text = link.getText().trim();
//     String href = link.getAttribute("href");

//     if (text.toLowerCase().contains("film")
//             || text.toLowerCase().contains("movie")) {
//         System.out.println("Link Text: " + text);
//         System.out.println("Link URL: " + href);
//     }
// }

// By filmsTab = By.xpath(
//     "//a[contains(@href,'/feed/storefront')]"
// );

// wrapper.click(filmsTab);
//     // Locate Top Selling section
//     By topSellingCarousel = By.xpath(
//         "//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//div[@id='dismissible']"
//     );

//     By nextButton = By.xpath(
//         "//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//button[@aria-label='Next']"
//     );

//     By movieLocator = By.xpath(
//         "//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//ytd-grid-movie-renderer"
//     );

//     // Scroll to Top Selling section
//     wrapper.scrollToElement(topSellingCarousel);

//     // Scroll horizontally to the extreme right
//     wrapper.clickNextUntilEnd(nextButton, movieLocator);

//     // Get maturity rating of the last movie
//     By maturityRatingLocator = By.xpath(
//         "(//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//badge-shape[@role='img'])[last()]"
//     );

//     String maturityRating = wrapper.getText(maturityRatingLocator).trim();

//     System.out.println("Last Movie Maturity Rating: " + maturityRating);

//     // Soft Assert: Movie should be marked A for Mature
//     softAssert.assertEquals(
//         maturityRating,
//         "A",
//         "Last movie is not marked A for Mature"
//     );

//     // Get category details of the last movie
//     By categoryLocator = By.xpath(
//         "(//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//span[contains(@class,'grid-movie-renderer-metadata')])[last()]"
//     );

//     String categoryDetails = wrapper.getText(categoryLocator).trim();

//     // Extract category, excluding release year
//     String category = categoryDetails.split("•")[0].trim();

//     System.out.println("Last Movie Category: " + category);

//     // Soft Assert: Movie category should exist
//     softAssert.assertTrue(
//         !category.isEmpty(),
//         "Movie category is missing: " + categoryDetails
//     );

//     // Verify all soft assertions
//     softAssert.assertAll();
// }

// @Test
// public void testCase03() {
//     Wrappers wrapper = new Wrappers(driver);
//     SoftAssert softAssert = new SoftAssert();

//     driver.get("https://www.youtube.com/");

//     // Click the Music tab
//     By musicTab = By.xpath(
//         "//a[@href='/channel/UC-9-kyTW8ZkZNDHQJ6FgpwQ']"
//     );

//     wrapper.click(musicTab);

//     // Locate the rightmost playlist in the first section
//     By playlistNameLocator = By.xpath(
//         "//span[contains(@class,'ytAttributedStringHost') and normalize-space()='Telugu Hits 2026']"
//     );

//     wrapper.scrollToElement(playlistNameLocator);

//     String playlistName = wrapper.getText(playlistNameLocator);
//     System.out.println("Playlist Name: " + playlistName);

//     By songCountLocator = By.xpath(
//         "//yt-lockup-metadata-view-model[.//span[normalize-space()='Telugu Hits 2026']]" +
//         "/ancestor::yt-lockup-view-model[1]//div[contains(@class,'ytBadgeShapeText')]"
//     );

//     String songCountText = wrapper.getText(songCountLocator);

//     int songCount = Integer.parseInt(
//         songCountText.replaceAll("[^0-9]", "")
//     );

//     System.out.println("Number of Songs: " + songCount);

//     softAssert.assertTrue(
//         songCount <= 50,
//         "Playlist contains more than 50 songs"
//     );

//     softAssert.assertAll();
// }




// @Test
// public void testCase04() {
//     Wrappers wrapper = new Wrappers(driver);

//     // Open YouTube News directly
//     driver.get("https://www.youtube.com/feed/news_destination");

//     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

//     // Wait for news posts to load
//     By postLocator = By.cssSelector("ytd-post-renderer");

//     wait.until(
//         ExpectedConditions.numberOfElementsToBeMoreThan(postLocator, 2)
//     );

//     java.util.List<WebElement> posts =
//         driver.findElements(postLocator);

//     int totalLikes = 0;

//     // Read the first three news posts
//     for (int i = 0; i < 3; i++) {

//         WebElement post = posts.get(i);

//         // Get news title
//         java.util.List<WebElement> titleElements =
//             post.findElements(By.id("header"));

//         String title = titleElements.isEmpty()
//             ? "Title not available"
//             : titleElements.get(0).getText();

//         // Get news body
//         java.util.List<WebElement> bodyElements =
//             post.findElements(By.cssSelector("#home-content-text"));

//         String body = bodyElements.isEmpty()
//             ? "Body not available"
//             : bodyElements.get(0).getText();

//         System.out.println("\nNews Post " + (i + 1));
//         System.out.println("Title: " + title);
//         System.out.println("Body: " + body);

//         // Get likes; missing likes means zero
//         int likes = 0;

//         java.util.List<WebElement> likeElements =
//             post.findElements(By.cssSelector("#vote-count-middle"));

//         if (!likeElements.isEmpty()) {
//             String likeText = likeElements.get(0).getText().trim();

//             if (!likeText.isEmpty()) {
//                 try {
//                     likes = Integer.parseInt(
//                         likeText.replaceAll("[^0-9]", "")
//                     );
//                 } catch (NumberFormatException e) {
//                     likes = 0;
//                 }
//             }
//         }

//         System.out.println("Likes: " + likes);

//         totalLikes += likes;
//     }

//     System.out.println(
//         "\nTotal Likes on First 3 News Posts: " + totalLikes
//     );
// }


@Test
public void testCase02() {

    Wrappers wrapper = new Wrappers(driver);
    SoftAssert softAssert = new SoftAssert();

    driver.get("https://www.youtube.com/");

By filmsTab = By.xpath(
    "//a[contains(@href,'/feed/storefront')]"
);

wrapper.scrollToElement(filmsTab);
wrapper.click(filmsTab);
    // Locate Top Selling section
    By topSellingCarousel = By.xpath(
        "//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//div[@id='dismissible']"
    );

    By nextButton = By.xpath(
        "//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//button[@aria-label='Next']"
    );

    By movieLocator = By.xpath(
        "//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//ytd-grid-movie-renderer"
    );

    // Scroll to Top Selling section
    wrapper.scrollToElement(topSellingCarousel);

    // Click Next arrows until the end
    wrapper.clickNextUntilEnd(nextButton, movieLocator);

    // Get maturity rating of last movie
    By maturityRatingLocator = By.xpath(
        "(//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//badge-shape[@role='img'])[last()]"
    );

    String maturityRating =
        wrapper.getText(maturityRatingLocator).trim();

    System.out.println(
        "Last Movie Maturity Rating: " + maturityRating
    );

    softAssert.assertEquals(
        maturityRating,
        "A",
        "Last movie is not marked A for Mature"
    );

    // Get category of last movie
    By categoryLocator = By.xpath(
        "(//*[normalize-space()='Top selling']/ancestor::ytd-shelf-renderer[1]//span[contains(@class,'grid-movie-renderer-metadata')])[last()]"
    );

    String categoryDetails =
        wrapper.getText(categoryLocator).trim();

    String category = categoryDetails.split("•")[0].trim();

    System.out.println("Last Movie Category: " + category);

    softAssert.assertTrue(
        !category.isEmpty(),
        "Movie category is missing"
    );

    softAssert.assertAll();
}



@Test
public void testCase03() {

    Wrappers wrapper = new Wrappers(driver);
    SoftAssert softAssert = new SoftAssert();

    // Open YouTube homepage
driver.get("https://www.youtube.com/");

// Click Music tab
By musicTab = By.xpath(
    "//a[contains(@href,'UC-9-kyTW8ZkZNDHQJ6FgpwQ')]"
);

wrapper.scrollToElement(musicTab);
wrapper.click(musicTab);

// Wait for Music page to load
new WebDriverWait(driver, Duration.ofSeconds(20))
    .until(ExpectedConditions.urlContains("UC-9-kyTW8ZkZNDHQJ6FgpwQ"));
    
    
    // Locate the rightmost playlist in the first section
    By playlistNameLocator = By.xpath(
        "//span[contains(@class,'ytAttributedStringHost') and normalize-space()='Telugu Hits 2026']"
    );

    wrapper.scrollToElement(playlistNameLocator);

    String playlistName =
        wrapper.getText(playlistNameLocator);

    System.out.println("Playlist Name: " + playlistName);

    // Get number of songs
    By songCountLocator = By.xpath(
        "//yt-lockup-metadata-view-model[.//span[normalize-space()='Telugu Hits 2026']]" +
        "/ancestor::yt-lockup-view-model[1]//div[contains(@class,'ytBadgeShapeText')]"
    );

    String songCountText =
        wrapper.getText(songCountLocator);

    int songCount = Integer.parseInt(
        songCountText.replaceAll("[^0-9]", "")
    );

    System.out.println("Number of Songs: " + songCount);

    softAssert.assertTrue(
        songCount <= 50,
        "Playlist contains more than 50 songs"
    );

    softAssert.assertAll();
}


@Test
public void testCase04() {

    Wrappers wrapper = new Wrappers(driver);

    // Step 1: Open YouTube News directly
    driver.get("https://www.youtube.com/feed/news_destination");

    WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(30)
    );

    // Step 2: Wait until at least 3 news posts are available
    By postLocator = By.cssSelector("ytd-post-renderer");

    wait.until(
        ExpectedConditions.numberOfElementsToBeMoreThan(
            postLocator, 2
        )
    );

    // Step 3: Get the first 3 news posts
    java.util.List<WebElement> posts =
        driver.findElements(postLocator);

    int totalLikes = 0;

    for (int i = 0; i < 3; i++) {

        WebElement post = posts.get(i);

        // Get post title
        java.util.List<WebElement> titleElements =
            post.findElements(By.id("header"));

        String title = titleElements.isEmpty()
            ? "Title not available"
            : titleElements.get(0).getText().trim();

        // Get post body
        java.util.List<WebElement> bodyElements =
            post.findElements(
                By.cssSelector("#home-content-text")
            );

        String body = bodyElements.isEmpty()
            ? "Body not available"
            : bodyElements.get(0).getText().trim();

        // Get likes
        int likes = 0;

        java.util.List<WebElement> likeElements =
            post.findElements(
                By.cssSelector("#vote-count-middle")
            );

        if (!likeElements.isEmpty()) {

            String likeText =
                likeElements.get(0).getText().trim();

            if (!likeText.isEmpty()) {
                try {
                    likes = Integer.parseInt(
                        likeText.replaceAll("[^0-9]", "")
                    );
                } catch (NumberFormatException e) {
                    likes = 0;
                }
            }
        }

        // Print post details
        System.out.println("\nNews Post " + (i + 1));
        System.out.println("Title: " + title);
        System.out.println("Body: " + body);
        System.out.println("Likes: " + likes);

        totalLikes += likes;
    }

    // Step 4: Print total likes
    System.out.println(
        "\nTotal Likes on First 3 News Posts: " + totalLikes
    );
}

@Test(
    dataProvider = "excelData",
    dataProviderClass = ExcelDataProvider.class
)
public void testCase05(String searchItem) {

    Wrappers wrapper = new Wrappers(driver);

    long targetViews = 100000000L; // 10 Crore
    long totalViews = 0;

    java.util.Set<String> processedVideos =
        new java.util.HashSet<>();

    try {
        // Step 1: Search for the keyword
        String searchUrl =
            "https://www.youtube.com/results?search_query="
            + java.net.URLEncoder.encode(
                searchItem,
                java.nio.charset.StandardCharsets.UTF_8
            );

        driver.get(searchUrl);

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));

        By videoLocator =
            By.cssSelector("ytd-video-renderer");

        wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                videoLocator
            )
        );

        int noNewResultsCount = 0;

        // Step 2: Collect views until 10 Crore is reached
        while (totalViews < targetViews &&
               noNewResultsCount < 3) {

            java.util.List<WebElement> videos =
                driver.findElements(videoLocator);

            int previousCount = processedVideos.size();

            for (WebElement video : videos) {

                String videoUrl;

                try {
                    videoUrl = video.findElement(
                        By.cssSelector("a#video-title")
                    ).getAttribute("href");

                } catch (Exception e) {
                    continue;
                }

                // Avoid counting the same video twice
                if (videoUrl == null ||
                    videoUrl.isEmpty() ||
                    processedVideos.contains(videoUrl)) {
                    continue;
                }

                processedVideos.add(videoUrl);

                long views = 0;

                java.util.List<WebElement> metadata =
                    video.findElements(
                        By.cssSelector("#metadata-line span")
                    );

                for (WebElement item : metadata) {

                    String viewText = item.getText().trim();

                    if (viewText.toLowerCase().contains("view")) {
                        views = convertViewsToNumber(viewText);
                        break;
                    }
                }

                totalViews += views;

                System.out.println(
                    "Search: " + searchItem
                    + " | Video: " + videoUrl
                    + " | Views: " + views
                    + " | Total Views: " + totalViews
                );

                if (totalViews >= targetViews) {
                    break;
                }
            }

            // Step 3: Check whether new videos were loaded
            if (processedVideos.size() == previousCount) {
                noNewResultsCount++;
            } else {
                noNewResultsCount = 0;
            }

            // Step 4: Scroll down to load more videos
            if (totalViews < targetViews &&
                noNewResultsCount < 3) {

                int previousVideoCount = videos.size();

                wrapper.scrollPageDown();

                try {
                    wait.until(
                        ExpectedConditions
                            .numberOfElementsToBeMoreThan(
                                videoLocator,
                                previousVideoCount
                            )
                    );

                } catch (
                    org.openqa.selenium.TimeoutException e
                ) {
                    noNewResultsCount++;
                }
            }
        }

        // Step 5: Print final results
        System.out.println("\n========== FINAL RESULT ==========");
        System.out.println("Search Item: " + searchItem);
        System.out.println(
            "Total Videos Processed: " + processedVideos.size()
        );
        System.out.println("Total Views: " + totalViews);
        System.out.println("Target Views: " + targetViews);

        if (totalViews >= targetViews) {
            System.out.println("10 Crore views target reached.");
        } else {
            System.out.println(
                "Could not reach 10 Crore with loaded results."
            );
        }

        System.out.println("=================================");

    } catch (Exception e) {
        System.out.println(
            "Error processing search item: " + searchItem
        );
        e.printStackTrace();
        throw new RuntimeException(e);
    }
}


private long convertViewsToNumber(String viewText) {

    String value = viewText.toUpperCase()
            .replace("VIEWS", "")
            .replace("VIEW", "")
            .replace(",", "")
            .trim();

    try {
        if (value.endsWith("K")) {
            return (long) (Double.parseDouble(
                value.substring(0, value.length() - 1).trim()
            ) * 1000);
        }

        if (value.endsWith("M")) {
            return (long) (Double.parseDouble(
                value.substring(0, value.length() - 1).trim()
            ) * 1000000);
        }

        if (value.endsWith("B")) {
            return (long) (Double.parseDouble(
                value.substring(0, value.length() - 1).trim()
            ) * 1000000000);
        }

        return (long) Double.parseDouble(value);

    } catch (NumberFormatException e) {
        return 0;
    }
}

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}