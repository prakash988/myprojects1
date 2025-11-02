package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcFinancingProviderContextEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancingProviderEO}
 * </p>
 * <p>
 * Description: Financing provider EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 100 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancingProviderEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_ID_NULLABLE, unique = true)
	private BCcDataId financingProviderId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_CONTEXT_NULLABLE)
	@Type(type = BCcFinancingProviderContextEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_CONTEXT_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_CONTEXT_NULLABLE, length = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_CONTEXT_LENGTH)
	private BCnFinancingProviderContext financingProviderContext;

	@Nullable(BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_NAME_NULLABLE, length = BCcgMetadata.LSY_FINANCING_PROVIDER_ENTITY.FINANCING_PROVIDER_NAME_LENGTH)
	private String financingProviderName;

	/**
	 * Constructs {@link BCcFinancingProviderEO}
	 */
	public BCcFinancingProviderEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancingProviderId();
	}

	@Override
	public BCcDataId getItemId() {
		return getFinancingProviderId();
	}

	@Override
	public String getItemCode() {
		throw new UnsupportedOperationException("Method getItemCode is not supported.");
	}

	@Override
	public String getItemName() {
		return getFinancingProviderName();
	}

	/**
	 * @return the mandant
	 */
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @return the financingProviderId
	 */
	public BCcDataId getFinancingProviderId() {
		return financingProviderId;
	}

	/**
	 * @return the financingProviderContext
	 */
	public BCnFinancingProviderContext getFinancingProviderContext() {
		return financingProviderContext;
	}

	/**
	 * @return the financingProviderName
	 */
	public String getFinancingProviderName() {
		return financingProviderName;
	}

}
