package com.bcpraha.prj.sdsc.dal.eo.resource;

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
import com.bcpraha.prj.sdsc.bl.common.resource.BCnSystemImageType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.resource.BCcSystemImageTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemImageEO}
 * </p>
 * <p>
 * Description: System image EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 29.11.2016 15:19:58
 * @version $Rev: 1106 $
 */

@Entity
@Table(name = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemImageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SYSTEM_IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SYSTEM_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SYSTEM_IMAGE_ID_NULLABLE, unique = true)
	private BCcDataId systemImageId;

	@Nullable(BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SYSTEM_IMAGE_TYPE_NULLABLE)
	@Type(type = BCcSystemImageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SYSTEM_IMAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.SYSTEM_IMAGE_TYPE_NULLABLE)
	private BCnSystemImageType systemImageType;

	@Nullable(BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_SYSTEM_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	/**
	 * Constructs {@link BCcSystemImageEO}
	 */
	public BCcSystemImageEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSystemImageId();
	}

	/**
	 * @return the systemImageId
	 */
	public BCcDataId getSystemImageId() {
		return systemImageId;
	}

	/**
	 * @return the systemImageType
	 */
	public BCnSystemImageType getSystemImageType() {
		return systemImageType;
	}

	/**
	 * @param aSystemImageType the systemImageType to set
	 */
	public void setSystemImageType(BCnSystemImageType aSystemImageType) {
		systemImageType = aSystemImageType;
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

}
