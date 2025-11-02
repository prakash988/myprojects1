package com.bcpraha.prj.sdsc.dal.eo.resource;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcImageEO}
 * </p>
 * <p>
 * Description: Image EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14. 10. 2016 14:38:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DRE_IMAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_IMAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_IMAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcImageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_IMAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_NULLABLE, unique = true)
	private BCcDataId imageId;

	@Nullable(BCcgMetadata.DRE_IMAGE_ENTITY.FILE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DRE_IMAGE_ENTITY.FILE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DRE_IMAGE_ENTITY.FILE_NAME_FIELD_NAME, nullable = BCcgMetadata.DRE_IMAGE_ENTITY.FILE_NAME_NULLABLE, length = BCcgMetadata.DRE_IMAGE_ENTITY.FILE_NAME_LENGTH)
	private String fileName;

	@Column(name = BCcgMetadata.DRE_IMAGE_ENTITY.TEMPORAL_FIELD_NAME, nullable = BCcgMetadata.DRE_IMAGE_ENTITY.TEMPORAL_NULLABLE)
	private boolean temporal;

	@OneToMany(mappedBy = BCcgEntityMetadata.RESPONSIVE_IMAGE_EO.IMAGE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcResponsiveImageEO> responsiveImageCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcImageEO}
	 */
	public BCcImageEO() {}

	@Override
	protected Object getBusinessKey() {
		return getImageId();
	}

	/**
	 * @return the imageId
	 */
	public BCcDataId getImageId() {
		return imageId;
	}

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param aFileName the fileName to set
	 */
	public void setFileName(String aFileName) {
		fileName = aFileName;
	}

	/**
	 * @return the temporal
	 */
	public boolean isTemporal() {
		return temporal;
	}

	/**
	 * @param aTemporal the temporal to set
	 */
	public void setTemporal(boolean aTemporal) {
		temporal = aTemporal;
	}

	/**
	 * @return the responsiveImageCollection
	 */
	public Collection<BCcResponsiveImageEO> getResponsiveImageCollection() {
		return responsiveImageCollection;
	}

}
