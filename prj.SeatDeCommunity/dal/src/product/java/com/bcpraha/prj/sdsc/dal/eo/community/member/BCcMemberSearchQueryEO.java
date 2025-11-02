package com.bcpraha.prj.sdsc.dal.eo.community.member;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMemberSearchQueryEO}
 * </p>
 * <p>
 * Description: Member search query
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 2. 6. 2017 8:45:46
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEQUENCE_NAME)
})
public class BCcMemberSearchQueryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_SEARCH_QUERY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_SEARCH_QUERY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_SEARCH_QUERY_ID_NULLABLE, unique = true)
	private BCcDataId memberSearchQueryId;

	@Nullable(BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEARCH_QUERY_NULLABLE)
	@Size(max = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEARCH_QUERY_LENGTH)
	@Column(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEARCH_QUERY_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEARCH_QUERY_NULLABLE, length = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.SEARCH_QUERY_LENGTH)
	private String searchQuery;

	@Nullable(BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.LAST_USAGE_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.LAST_USAGE_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.LAST_USAGE_AT_NULLABLE)
	private Date lastUsageAt;

	@Nullable(BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.USAGE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.USAGE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_SEARCH_QUERY_ENTITY.USAGE_COUNT_NULLABLE)
	private Integer usageCount;

	@Override
	protected Object getBusinessKey() {
		return getMemberSearchQueryId();
	}

	/**
	 * @return the member
	 */
	public BCcMemberEO getMember() {
		return member;
	}

	/**
	 * @param aMember the member to set
	 */
	public void setMember(BCcMemberEO aMember) {
		member = aMember;
	}

	/**
	 * @return the searchQuery
	 */
	public String getSearchQuery() {
		return searchQuery;
	}

	/**
	 * @param aSearchQuery the searchQuery to set
	 */
	public void setSearchQuery(String aSearchQuery) {
		searchQuery = aSearchQuery;
	}

	/**
	 * @return the lastUsageAt
	 */
	public Date getLastUsageAt() {
		return lastUsageAt;
	}

	/**
	 * @param aLastUsageAt the lastUsageAt to set
	 */
	public void setLastUsageAt(Date aLastUsageAt) {
		lastUsageAt = aLastUsageAt;
	}

	/**
	 * @return the usageCount
	 */
	public Integer getUsageCount() {
		return usageCount;
	}

	/**
	 * @param aUsageCount the usageCount to set
	 */
	public void setUsageCount(Integer aUsageCount) {
		usageCount = aUsageCount;
	}

	/**
	 * @return the memberSearchQueryId
	 */
	public BCcDataId getMemberSearchQueryId() {
		return memberSearchQueryId;
	}

}
