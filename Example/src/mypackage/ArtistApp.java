package mypackage;

	import java.util.Scanner;

	class Artist {
	    private int artistId;
	    private String artistName;
	    private String artistType;
	    private int experience;

	    public Artist(int artistId, String artistName, String artistType, int experience) {
	        this.artistId = artistId;
	        this.artistName = artistName;
	        this.artistType = artistType;
	        this.experience = experience;
	    }

	    public int getArtistId() { return artistId; }
	    public String getArtistName() { return artistName; }
	    public String getArtistType() { return artistType; }
	    public int getExperience() { return experience; }
	}

	class Singer extends Artist {
	    private int noOfSong;

	    public Singer(int artistId, String artistName, String artistType, int experience, int noOfSong) {
	        super(artistId, artistName, artistType, experience);
	        this.noOfSong = noOfSong;
	    }

	    public double calculatePaymentOfSinger() {
	        return getExperience() * noOfSong * 10000.0;
	    }
	}

	class Dancer extends Artist {
	    private int noOfChoreography;

	    public Dancer(int artistId, String artistName, String artistType, int experience, int noOfChoreography) {
	        super(artistId, artistName, artistType, experience);
	        this.noOfChoreography = noOfChoreography;
	    }

	    public double calculatePaymentOfDancer() {
	        return getExperience() * noOfChoreography * 10000.0;
	    }
	}

	public class ArtistApp {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Artist id");
	        int id = Integer.parseInt(sc.nextLine().trim());

	        System.out.println("Enter Artist name");
	        String name = sc.nextLine().trim();

	        System.out.println("Enter Artist type");
	        String type = sc.nextLine().trim();

	        if (!type.equals("Singer") && !type.equals("Dancer")) {
	            System.out.println(type + " is an invalid artist type");
	            sc.close();
	            return;
	        }

	        System.out.println("Enter years of experience");
	        int exp = Integer.parseInt(sc.nextLine().trim());

	        if (type.equals("Singer")) {
	            System.out.println("Enter number of songs");
	            int songs = Integer.parseInt(sc.nextLine().trim());
	            Singer s = new Singer(id, name, type, exp, songs);
	            System.out.println("Payment of Singer is " + s.calculatePaymentOfSinger());
	        } else {
	            System.out.println("Enter number of choreographies done");
	            int choreos = Integer.parseInt(sc.nextLine().trim());
	            Dancer d = new Dancer(id, name, type, exp, choreos);
	            System.out.println("Payment of Dancer is " + d.calculatePaymentOfDancer());
	        }

	        sc.close();
	    }
	}

