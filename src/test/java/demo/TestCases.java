package demo;
import java.util.List;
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

    // Navigate to YouTube About page
    driver.get("https://www.youtube.com/about/");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // YouTube redirects to about.youtube
    wait.until(ExpectedConditions.urlContains("about.youtube"));

    // Retrieve About page content
    By aboutMessage = By.tagName("body");

    wait.until(ExpectedConditions.presenceOfElementLocated(aboutMessage));

    String message = wrapper.getText(aboutMessage);

    System.out.println("YouTube About Page Message:");
    System.out.println(message);

    softAssert.assertTrue(
        driver.getCurrentUrl().contains("about.youtube"),
        "Failed to navigate to YouTube About page"
    );

    softAssert.assertAll();
}


@Test
public void testCase02() {

    Wrappers wrapper = new Wrappers(driver);
    SoftAssert softAssert = new SoftAssert();

    // Step 1: Open YouTube
    driver.get("https://www.youtube.com");

    // Step 2: Click More
    By moreButton = By.cssSelector(
        "ytd-guide-entry-renderer a[title='More']"
    );
    wrapper.click(moreButton);

    // Step 3: Click Movies & TV
    By filmsTab = By.cssSelector(
        "ytd-guide-entry-renderer a[title='Movies & TV']"
    );

    new WebDriverWait(driver, Duration.ofSeconds(15))
        .until(ExpectedConditions.visibilityOfElementLocated(filmsTab));

    wrapper.click(filmsTab);

    new WebDriverWait(driver, Duration.ofSeconds(20))
        .until(ExpectedConditions.urlContains("/feed/storefront"));

    System.out.println("Successfully navigated to Movies & TV.");

    // Step 4: Locate Top Selling carousel
    By topSellingCarousel = By.xpath(
        "//*[normalize-space()='Top selling']" +
        "/ancestor::ytd-shelf-renderer[1]//div[@id='dismissible']"
    );

    By nextButton = By.xpath(
        "//*[normalize-space()='Top selling']" +
        "/ancestor::ytd-shelf-renderer[1]//button[@aria-label='Next']"
    );

    By movieLocator = By.xpath(
        "//*[normalize-space()='Top selling']" +
        "/ancestor::ytd-shelf-renderer[1]//ytd-grid-movie-renderer"
    );

    wrapper.scrollToElement(topSellingCarousel);

    // Step 5: Click Next until the carousel reaches the end
    wrapper.clickNextUntilEnd(nextButton, movieLocator);

    // Step 6: Get the last movie card
    By lastMovieLocator = By.xpath(
        "(//*[normalize-space()='Top selling']" +
        "/ancestor::ytd-shelf-renderer[1]" +
        "//ytd-grid-movie-renderer)[last()]"
    );

    WebElement lastMovie = driver.findElement(lastMovieLocator);

    // Step 7: Get maturity rating (A)
    By maturityRatingLocator = By.cssSelector(
        "badge-shape.ytBadgeShapeMedia .ytBadgeShapeText"
    );

    String maturityRating = lastMovie
        .findElement(maturityRatingLocator)
        .getText()
        .trim();

    System.out.println(
        "Last Movie Maturity Rating: " + maturityRating
    );

    softAssert.assertEquals(
        maturityRating,
        "A",
        "Last movie is not marked A for Mature"
    );

    // Step 8: Get movie category
    By categoryLocator = By.cssSelector(
        "span.grid-movie-renderer-metadata"
    );

    String categoryDetails = lastMovie
        .findElement(categoryLocator)
        .getText()
        .trim();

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

    // Step 1: Open YouTube
    driver.get("https://www.youtube.com");

    // Step 2: Click More in the sidebar
    By moreButton = By.cssSelector(
        "ytd-guide-entry-renderer a[title='More']"
    );

    wrapper.click(moreButton);

    // Step 3: Wait for Music link to become visible
    By musicTab = By.cssSelector(
        "ytd-guide-entry-renderer a[title='Music']"
    );

    new WebDriverWait(driver, Duration.ofSeconds(15))
        .until(ExpectedConditions.visibilityOfElementLocated(musicTab));

    // Step 4: Click Music
    wrapper.click(musicTab);

    new WebDriverWait(driver, Duration.ofSeconds(20))
        .until(ExpectedConditions.urlContains(
            "UC-9-kyTW8ZkZNDHQJ6FgpwQ"
        ));

    System.out.println("Successfully navigated to Music.");

    // Step 5: Get playlist name
    By playlistNameLocator = By.xpath(
        "//span[contains(@class,'ytAttributedStringHost') " +
        "and normalize-space()='Telugu Hits 2026']"
    );

    wrapper.scrollToElement(playlistNameLocator);

    String playlistName = wrapper.getText(playlistNameLocator).trim();

    System.out.println("Playlist Name: " + playlistName);

    // Step 6: Get number of songs
    By songCountLocator = By.xpath(
        "//yt-lockup-metadata-view-model" +
        "[.//span[normalize-space()='Telugu Hits 2026']]" +
        "/ancestor::yt-lockup-view-model[1]" +
        "//div[contains(@class,'ytBadgeShapeText')]"
    );

    String songCountText = wrapper.getText(songCountLocator);

    int songCount = Integer.parseInt(
        songCountText.replaceAll("[^0-9]", "")
    );

    System.out.println("Number of Songs: " + songCount);

    // Step 7: Validate playlist song count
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

    int maxScrollAttempts = 12;
    int scrollAttempts = 0;
    int noNewResultsCount = 0;

    try {
        // Step 1: Open YouTube
        driver.get("https://www.youtube.com");

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(30));

        // Step 2: Wait for YouTube page to load
        wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.tagName("body")
            )
        );

        // Step 3: Locate YouTube search box
        By searchBox = By.cssSelector(
            "input#search, input[name='search_query']"
        );

        By searchButton = By.cssSelector(
            "button#search-icon-legacy, button[aria-label='Search']"
        );

        // Step 4: Search using the Excel value
        wrapper.type(searchBox, searchItem);

        System.out.println(
            "Searching YouTube for: " + searchItem
        );

        wrapper.click(searchButton);

        // Step 5: Wait for search results
        By videoLocator =
            By.cssSelector("ytd-video-renderer");

        wait.until(
            ExpectedConditions.presenceOfElementLocated(
                videoLocator
            )
        );

        // Step 6: Collect video views
        while (totalViews < targetViews
                && scrollAttempts < maxScrollAttempts
                && noNewResultsCount < 3) {

            java.util.List<WebElement> videos =
                driver.findElements(videoLocator);

            int previousVideoCount = videos.size();
            int previousProcessedCount = processedVideos.size();

            for (WebElement video : videos) {

                if (totalViews >= targetViews) {
                    break;
                }

                try {
                    String videoUrl = video.findElement(
                        By.cssSelector("a#video-title")
                    ).getAttribute("href");

                    if (videoUrl == null
                            || videoUrl.isEmpty()
                            || processedVideos.contains(videoUrl)) {
                        continue;
                    }

                    java.util.List<WebElement> metadataElements =
                        video.findElements(
                            By.cssSelector("#metadata-line, #metadata")
                        );

                    String metadataText = "";

                    for (WebElement metadata : metadataElements) {
                        metadataText += " " + metadata.getText();
                    }

                    java.util.regex.Pattern pattern =
                        java.util.regex.Pattern.compile(
                            "(?i)([0-9]+(?:[.,][0-9]+)?\\s*[KMB])"
                            + "|([0-9,]+\\s*views?)"
                        );

                    java.util.regex.Matcher matcher =
                        pattern.matcher(metadataText);

                    long views = 0;
                    String viewText = "Not found";

                    if (matcher.find()) {
                        viewText = matcher.group(1) != null
                            ? matcher.group(1)
                            : matcher.group(2);

                        views = convertViewsToNumber(viewText);
                    }

                    processedVideos.add(videoUrl);
                    totalViews += views;

                    System.out.println(
                        "Search: " + searchItem
                        + " | Video: " + videoUrl
                        + " | Views Text: " + viewText
                        + " | Views: " + views
                        + " | Total Views: " + totalViews
                    );

                } catch (
                    org.openqa.selenium.StaleElementReferenceException e
                ) {
                    continue;
                }
            }

            if (processedVideos.size() == previousProcessedCount) {
                noNewResultsCount++;
            } else {
                noNewResultsCount = 0;
            }

            if (totalViews >= targetViews
                    || scrollAttempts >= maxScrollAttempts
                    || noNewResultsCount >= 3) {
                break;
            }

            wrapper.scrollPageDown();
            scrollAttempts++;

            try {
                wait.until(
                    ExpectedConditions.numberOfElementsToBeMoreThan(
                        videoLocator,
                        previousVideoCount
                    )
                );

                noNewResultsCount = 0;

            } catch (org.openqa.selenium.TimeoutException e) {
                noNewResultsCount++;

                System.out.println(
                    "No additional videos loaded. Attempt: "
                    + noNewResultsCount
                );
            }
        }

        // Step 7: Print final result
        System.out.println("\n========== FINAL RESULT ==========");
        System.out.println("Search Item: " + searchItem);
        System.out.println(
            "Total Videos Processed: " + processedVideos.size()
        );
        System.out.println("Total Views: " + totalViews);
        System.out.println("Target Views: " + targetViews);
        System.out.println("Scroll Attempts: " + scrollAttempts);

        if (totalViews >= targetViews) {
            System.out.println("10 Crore views target reached.");
        } else {
            System.out.println("10 Crore views target not reached.");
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