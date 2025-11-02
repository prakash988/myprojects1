package com.bcpraha.prj.sdsc.dal.eo.resource;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.resource.BCcImageTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcResponsiveImageEO}
 * </p>
 * <p>
 * Description: The responsive image
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14. 10. 2016 14:42:22
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcResponsiveImageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESPONSIVE_IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESPONSIVE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESPONSIVE_IMAGE_ID_NULLABLE, unique = true)
	private BCcDataId responsiveImageId;

	@Nullable(BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	@Nullable(BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.EAGER, cascade = {
			CascadeType.ALL
	}, optional = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESOURCE_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	private BCcResourceDataEO resourceData;

	@Nullable(BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_TYPE_NULLABLE)
	@Type(type = BCcImageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.IMAGE_TYPE_NULLABLE)
	private BCnImageType imageType;

	@Nullable(BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.WIDTH_NULLABLE)
	@Column(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.WIDTH_FIELD_NAME, nullable = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.WIDTH_NULLABLE)
	private Integer width;

	@Nullable(BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.HEIGHT_NULLABLE)
	@Column(name = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.HEIGHT_FIELD_NAME, nullable = BCcgMetadata.DRE_RESPONSIVE_IMAGE_ENTITY.HEIGHT_NULLABLE)
	private Integer height;

	/**
	 * Constructs {@link BCcResponsiveImageEO}
	 */
	public BCcResponsiveImageEO() {}

	@Override
	protected Object getBusinessKey() {
		return getResponsiveImageId();
	}

	/**
	 * @return the responsiveImageId
	 */
	public BCcDataId getResponsiveImageId() {
		return responsiveImageId;
	}

	/**
	 * @return the image
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * @param aImage the image to set
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
	}

	/**
	 * @return the resourceData
	 */
	public BCcResourceDataEO getResourceData() {
		return resourceData;
	}

	/**
	 * @param aResourceData the resourceData to set
	 */
	public void setResourceData(BCcResourceDataEO aResourceData) {
		resourceData = aResourceData;
	}

	/**
	 * @return the imageType
	 */
	public BCnImageType getImageType() {
		return imageType;
	}

	/**
	 * @param aImageType the imageType to set
	 */
	public void setImageType(BCnImageType aImageType) {
		imageType = aImageType;
	}

	/**
	 * @return the width
	 */
	public Integer getWidth() {
		return width;
	}

	/**
	 * @param aWidth the width to set
	 */
	public void setWidth(Integer aWidth) {
		width = aWidth;
	}

	/**
	 * @return the height
	 */
	public Integer getHeight() {
		return height;
	}

	/**
	 * @param aHeight the height to set
	 */
	public void setHeight(Integer aHeight) {
		height = aHeight;
	}

}
