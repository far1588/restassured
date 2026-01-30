package pojoclass.Utility;

public class EcommerceCatPojo {

	private String Category;
	private String CategoryDescription;
	
	public EcommerceCatPojo() {}

	public EcommerceCatPojo(String category, String categoryDescription) {
		super();
		Category = category;
		CategoryDescription = categoryDescription;
	}

	public String getCategory() {
		return Category;
	}

	public void setCategory(String category) {
		Category = category;
	}

	public String getCategoryDescription() {
		return CategoryDescription;
	}

	public void setCategoryDescription(String categoryDescription) {
		CategoryDescription = categoryDescription;
	}
	
	
}