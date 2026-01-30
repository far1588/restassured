package pojoclass.Utility;

public class EcommerceSubCatPojo {
	String SubCategory;
	String SubCategoryDescription;
	
	public EcommerceSubCatPojo() {}

	public EcommerceSubCatPojo(String subCategory, String subCategoryDescription) {
		super();
		SubCategory = subCategory;
		SubCategoryDescription = subCategoryDescription;
	}

	/**
	 * @return the subCategory
	 */
	public String getSubCategory() {
		return SubCategory;
	}

	/**
	 * @param subCategory the subCategory to set
	 */
	public void setSubCategory(String subCategory) {
		SubCategory = subCategory;
	}

	/**
	 * @return the subCategoryDescription
	 */
	public String getSubCategoryDescription() {
		return SubCategoryDescription;
	}

	/**
	 * @param subCategoryDescription the subCategoryDescription to set
	 */
	public void setSubCategoryDescription(String subCategoryDescription) {
		SubCategoryDescription = subCategoryDescription;
	}
	
	
}
