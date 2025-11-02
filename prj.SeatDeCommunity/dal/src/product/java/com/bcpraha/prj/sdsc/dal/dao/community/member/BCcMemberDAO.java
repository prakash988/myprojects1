package com.bcpraha.prj.sdsc.dal.dao.community.member;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.search.Query;
import org.hibernate.LockMode;
import org.hibernate.search.FullTextSession;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.hibernate.search.BCcFullTextHighlighter;
import com.bcpraha.common.hibernate.search.BCcFullTextQueryBuilder;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcFullTextSearchExecutor;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberImageEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberSearchQueryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberContactEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberSearchQueryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserSessionEOMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.querydsl.core.Tuple;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcMemberDAO}
 * </p>
 * <p>
 * Description: Member DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2404 $
 * @date 17.10.2016 9:36:03
 */
@Repository
public class BCcMemberDAO extends BCcCommonDAO implements BCiMemberDAO {

	@Override
	public BCcMemberEO getMember(BCcDataId aMemberId, LockMode aLockMode) {
		BCcMemberEO memberEO = resolveData(BCcMemberEO.class, aMemberId, aLockMode);
		return memberEO;
	}

	@Override
	public BCcMemberEO getMemberByUser(BCcDataId aUserId, BCcDataId aDepartmentId) {
		BCcMemberEO memberEO = findMember(aUserId, aDepartmentId, true);
		return memberEO;
	}

	@Override
	public BCcMemberEO findMember(BCcDataId aUserId, BCcDataId aDepartmentId) {
		BCcMemberEO memberEO = findMember(aUserId, aDepartmentId, false);
		return memberEO;
	}

	/**
	 * Finds the member according the user
	 *
	 * @param aUserId the identifier of the user
	 * @param aDepartmentId the identifier of the department
	 * @param aExpected ...
	 * @return the member or <code>null</code>
	 */
	private BCcMemberEO findMember(BCcDataId aUserId, BCcDataId aDepartmentId, boolean aExpected) {
		BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
		HibernateQuery<BCcMemberEO> query = createDetachedQueryFrom(memberMetadata);

		query.where(memberMetadata.user.userId.eq(aUserId));
		query.where(memberMetadata.department.departmentId.eq(aDepartmentId));

		BCcMemberEO memberEO = findUniqueByQuery(query, aExpected);
		return memberEO;
	}

	@Override
	public BCcMemberEO insertMember(BCcMemberEO aMemberEO) {
		BCcMemberEO memberEO = insertData(aMemberEO, true);
		return memberEO;
	}

	@Override
	public Long getMemberCount(
			BCcDataId aDepartmentId,
			String aSearchPattern,
			Date aMemberCreateStartDate,
			Date aMemberCreateEndDate,
			Date aLastActivityStartDate,
			Date aLastActivityEndDate,
			BCnUserState aUserState) {
		BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
		HibernateQuery<BCcMemberEO> query = createDetachedQueryFrom(memberMetadata);

		appendMemberConditions(
				query,
				memberMetadata,
				aDepartmentId,
				aMemberCreateStartDate,
				aMemberCreateEndDate,
				aLastActivityStartDate,
				aLastActivityEndDate,
				aUserState);

		Long count;
		if (StringUtils.isNotBlank(aSearchPattern)) {
			FullTextSession fullTextSession = getFullTextSession();
			BCcFullTextSearchExecutor fullTextSearchExecutor = getFullTextSearchExecutor();
			BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);

			Query fullTextQuery = fullTextQueryBuilder.buildQuery(
					BCcMemberEO.class,
					aSearchPattern,
					BCcgEntityMetadata.MEMBER_EO.HOBBY_DESCRIPTION,
					BCcgEntityMetadata.MEMBER_EO.SIGNATURE,
					BCcgEntityMetadata.MEMBER_EO.MEMBER_NAME);

			count = fullTextSearchExecutor.getFullTextResultTotalCount(
					fullTextSession.createFullTextQuery(fullTextQuery, BCcMemberEO.class),
					query,
					memberMetadata.memberId);
		}
		else {
			count = getCount(query);
		}

		return count;
	}

	@Override
	public List<BCcMemberEO> getMemberList(
			BCcDataId aDepartmentId,
			String aSearchPattern,
			Date aMemberCreateStartDate,
			Date aMemberCreateEndDate,
			Date aLastActivityStartDate,
			Date aLastActivityEndDate,
			BCnUserState aUserState,
			Integer aStartIndex,
			Integer aRecordCount) {
		BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
		HibernateQuery<BCcMemberEO> query = createDetachedQueryFrom(memberMetadata);

		appendMemberConditions(
				query,
				memberMetadata,
				aDepartmentId,
				aMemberCreateStartDate,
				aMemberCreateEndDate,
				aLastActivityStartDate,
				aLastActivityEndDate,
				aUserState);

		List<BCcMemberEO> recordList;
		if (StringUtils.isNotBlank(aSearchPattern)) {
			FullTextSession fullTextSession = getFullTextSession();
			BCcFullTextSearchExecutor fullTextSearchExecutor = getFullTextSearchExecutor();
			BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);

			Query fullTextQuery = fullTextQueryBuilder.buildQuery(
					BCcMemberEO.class,
					aSearchPattern,
					BCcgEntityMetadata.MEMBER_EO.HOBBY_DESCRIPTION,
					BCcgEntityMetadata.MEMBER_EO.SIGNATURE,
					BCcgEntityMetadata.MEMBER_EO.MEMBER_NAME);

			recordList = fullTextSearchExecutor.getSortedFullTextResultList(
					fullTextSession.createFullTextQuery(fullTextQuery, BCcMemberEO.class),
					query,
					memberMetadata.memberId,
					e -> e,
					BCcMemberEO::getMemberId,
					aStartIndex,
					aRecordCount);
		}
		else {
			query.orderBy(memberMetadata.user.lastName.asc());
			query.orderBy(memberMetadata.user.firstName.asc());
			query.orderBy(memberMetadata.memberId.asc());

			recordList = findAll(query, aStartIndex, aRecordCount);
		}

		return recordList;
	}

	@Override
	public Map<BCcDataId, String> getMemberSignatureHighlightedMap(String aSearchPattern, List<BCcMemberEO> aMemberList) {
		FullTextSession fullTextSession = getFullTextSession();
		Analyzer analyzer = fullTextSession.getSearchFactory().getAnalyzer(BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME);

		BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);
		Query query = fullTextQueryBuilder.buildQuery(BCcMemberEO.class, aSearchPattern, BCcgEntityMetadata.MEMBER_EO.SIGNATURE);
		BCcFullTextHighlighter highlighter = new BCcFullTextHighlighter(query);

		Map<BCcDataId, String> map = new HashMap<>();
		for (BCcMemberEO memberEO : aMemberList) {
			BCcDataId memberId = memberEO.getMemberId();

			String highlightedFragment = highlighter.getHighlightedValue(
					memberEO.getSignature(),
					BCcgEntityMetadata.MEMBER_EO.SIGNATURE,
					analyzer,
					1);

			if (highlightedFragment != null) {
				map.put(memberId, highlightedFragment);
			}
		}

		return map;
	}

	@Override
	public Map<BCcDataId, String> getMemberHobbyDescriptionHighlightedMap(String aSearchPattern, List<BCcMemberEO> aMemberList) {
		FullTextSession fullTextSession = getFullTextSession();
		Analyzer analyzer = fullTextSession.getSearchFactory().getAnalyzer(BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME);

		BCcFullTextQueryBuilder fullTextQueryBuilder = new BCcFullTextQueryBuilder(fullTextSession);
		Query query = fullTextQueryBuilder.buildQuery(BCcMemberEO.class, aSearchPattern, BCcgEntityMetadata.MEMBER_EO.HOBBY_DESCRIPTION);
		BCcFullTextHighlighter highlighter = new BCcFullTextHighlighter(query);

		Map<BCcDataId, String> map = new HashMap<>();
		for (BCcMemberEO memberEO : aMemberList) {
			BCcDataId memberId = memberEO.getMemberId();

			String highlightedFragment = highlighter.getHighlightedValue(
					memberEO.getHobbyDescription(),
					BCcgEntityMetadata.MEMBER_EO.HOBBY_DESCRIPTION,
					analyzer,
					1);

			if (highlightedFragment != null) {
				map.put(memberId, highlightedFragment);
			}
		}

		return map;
	}

	@Override
	public List<BCcMemberEO> getMemberList(BCcDataId aUserId) {
		BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
		HibernateQuery<BCcMemberEO> query = createDetachedQueryFrom(memberMetadata);

		if (aUserId != null) {
			query.where(memberMetadata.user.userId.eq(aUserId));
		}

		List<BCcMemberEO> recordList = findAll(query);

		return recordList;
	}

	@Override
	public List<BCcDataId> getMemberIdList(BCnEmailNotificationType aEmailNotificationType) {
		BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
		HibernateQuery<BCcMemberEO> query = createDetachedQueryFrom(memberMetadata);

		if (aEmailNotificationType != null) {
			query.where(memberMetadata.emailNotificationType.eq(aEmailNotificationType));
		}

		List<BCcDataId> recordIdList = findAll(query.select(memberMetadata.memberId));

		return recordIdList;
	}

	/**
	 * Appends member conditions
	 *
	 * @param aQuery the DSL query
	 * @param aMemberMetadata the member metadata
	 * @param aDepartmentId the department id
	 * @param aMemberCreateStartDate the member create start date
	 * @param aMemberCreateEndDate the member create end date
	 * @param aLastActivityStartDate the last member activity start date
	 * @param aLastActivityEndDate the last member activity end date
	 * @param aUserState the user state flag
	 */
	private void appendMemberConditions(
			HibernateQuery<BCcMemberEO> aQuery,
			BCcgMemberEOMetadata aMemberMetadata,
			BCcDataId aDepartmentId,
			Date aMemberCreateStartDate,
			Date aMemberCreateEndDate,
			Date aLastActivityStartDate,
			Date aLastActivityEndDate,
			BCnUserState aUserState) {
		BCsCommonDaoUtils.appendUserConditions(aQuery, aMemberMetadata.user, aUserState);

		if (aDepartmentId != null) {
			aQuery.where(aMemberMetadata.department.departmentId.eq(aDepartmentId));
		}

		if (aMemberCreateStartDate != null) {
			aQuery.where(aMemberMetadata.createDate.goe(aMemberCreateStartDate));
		}

		if (aMemberCreateEndDate != null) {
			aQuery.where(aMemberMetadata.createDate.loe(aMemberCreateEndDate));
		}

		if (aLastActivityStartDate != null || aLastActivityEndDate != null) {
			BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
			HibernateQuery<BCcUserSessionEO> subQuery = createDetachedQueryFrom(userSessionMetadata);

			subQuery.select(userSessionMetadata.userSessionId);

			subQuery.where(userSessionMetadata.user.userId.eq(aMemberMetadata.user.userId));

			if (aLastActivityStartDate != null) {
				subQuery.where(userSessionMetadata.lastActivityAt.goe(aLastActivityStartDate));
			}

			if (aLastActivityEndDate != null) {
				subQuery.where(userSessionMetadata.lastActivityAt.loe(aLastActivityEndDate));
			}

			aQuery.where(subQuery.exists());
		}
	}

	/* Member contact */

	@Override
	public BCcMemberContactEO getMemberContact(BCcDataId aMemberContactId, LockMode aLockMode) {
		BCcMemberContactEO memberContactEO = resolveData(BCcMemberContactEO.class, aMemberContactId, aLockMode);
		return memberContactEO;
	}

	@Override
	public BCcMemberContactEO findMemberContact(BCcDataId aMemberId, BCcDataId aContactMemberId) {
		BCcgMemberContactEOMetadata memberContactMetadata = BCcgMemberContactEOMetadata.memberContact;
		HibernateQuery<BCcMemberContactEO> query = createDetachedQueryFrom(memberContactMetadata);

		query.where(memberContactMetadata.member.memberId.eq(aMemberId));
		query.where(memberContactMetadata.contact.memberId.eq(aContactMemberId));

		BCcMemberContactEO memberContactEO = findUniqueByQuery(query, false);
		return memberContactEO;
	}

	@Override
	public BCcMemberContactEO findMemberContactByUser(BCcDataId aUserId, BCcDataId aContactMemberId) {
		BCcgMemberContactEOMetadata memberContactMetadata = BCcgMemberContactEOMetadata.memberContact;
		HibernateQuery<BCcMemberContactEO> query = createDetachedQueryFrom(memberContactMetadata);

		query.where(memberContactMetadata.member.user.userId.eq(aUserId));
		query.where(memberContactMetadata.contact.memberId.eq(aContactMemberId));

		BCcMemberContactEO memberContactEO = findUniqueByQuery(query, false);
		return memberContactEO;
	}

	@Override
	public BCcMemberContactEO insertMemberContact(BCcMemberContactEO aMemberContactEO) {

		BCcMemberContactEO memberContactEO = insertData(aMemberContactEO, true);

		BCcMemberEO memberEO = aMemberContactEO.getMember();
		memberEO.getMemberContactCollection().add(memberContactEO);

		return memberContactEO;
	}

	@Override
	public void deleteMemberContact(BCcMemberContactEO aMemberContactEO) {

		BCcMemberEO memberEO = aMemberContactEO.getMember();
		memberEO.getMemberContactCollection().remove(aMemberContactEO);

		deleteData(aMemberContactEO);
	}

	@Override
	public Long getMemberContactCount(
			BCcDataId aMemberId,
			BCnMemberContactState... aMemberContactStates) {
		BCcgMemberContactEOMetadata memberContactMetadata = BCcgMemberContactEOMetadata.memberContact;
		HibernateQuery<BCcMemberContactEO> query = createDetachedQueryFrom(memberContactMetadata);

		appendMemberContactConditions(query, memberContactMetadata, aMemberId, aMemberContactStates);

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCcMemberContactEO> getMemberContactList(
			BCcDataId aMemberId,
			BCnMemberContactState[] aMemberContactStates,
			Integer aStartIndex,
			Integer aRecordCount) {
		BCcgMemberContactEOMetadata memberContactMetadata = BCcgMemberContactEOMetadata.memberContact;
		HibernateQuery<BCcMemberContactEO> query = createDetachedQueryFrom(memberContactMetadata);

		appendMemberContactConditions(query, memberContactMetadata, aMemberId, aMemberContactStates);

		query.orderBy(memberContactMetadata.contactState.desc());
		query.orderBy(memberContactMetadata.contact.user.lastName.asc());
		query.orderBy(memberContactMetadata.contact.user.firstName.asc());
		query.orderBy(memberContactMetadata.contact.memberId.asc());

		List<BCcMemberContactEO> recordList = findAll(query, aStartIndex, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcMemberContactEO> getMemberContactList(
			BCcDataId aMemberId,
			BCcDataId aContactMemberId,
			Date aContactChangeStartDate,
			Date aContactChangeEndDate,
			BCnMemberContactState... aMemberContactStates) {
		BCcgMemberContactEOMetadata memberContactMetadata = BCcgMemberContactEOMetadata.memberContact;
		HibernateQuery<BCcMemberContactEO> query = createDetachedQueryFrom(memberContactMetadata);

		appendMemberContactConditions(query, memberContactMetadata, aMemberId, aMemberContactStates);

		if (aContactMemberId != null) {
			query.where(memberContactMetadata.contact.memberId.eq(aContactMemberId));
		}

		if (aContactChangeStartDate != null) {
			query.where(memberContactMetadata.contactChangedAt.goe(aContactChangeStartDate));
		}

		if (aContactChangeEndDate != null) {
			query.where(memberContactMetadata.contactChangedAt.loe(aContactChangeEndDate));
		}

		List<BCcMemberContactEO> recordList = findAll(query);

		return recordList;
	}

	/**
	 * Appends member contact conditions
	 *
	 * @param aQuery the DSL query
	 * @param aMemberContactMetadata the member contact metadata
	 * @param aMemberId the identifier of the member
	 * @param aMemberContactStates the array of the member contact states
	 */
	private void appendMemberContactConditions(
			HibernateQuery<BCcMemberContactEO> aQuery,
			BCcgMemberContactEOMetadata aMemberContactMetadata,
			BCcDataId aMemberId,
			BCnMemberContactState[] aMemberContactStates) {
		if (aMemberId != null) {
			aQuery.where(aMemberContactMetadata.member.memberId.eq(aMemberId));
		}

		if (aMemberContactStates != null && aMemberContactStates.length > 0) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMemberContactMetadata.contactState, aMemberContactStates, true));
		}
	}

	/* Member image */

	@Override
	public BCcMemberImageEO insertMemberImage(BCcMemberImageEO aMemberImageEO) {
		BCcMemberImageEO memberImageEO = insertData(aMemberImageEO, true);

		BCcMemberEO memberEO = aMemberImageEO.getMember();
		memberEO.getMemberImageCollection().add(memberImageEO);

		return memberImageEO;
	}

	@Override
	public void deleteMemberImage(BCcMemberImageEO aMemberImageEO) {
		BCcMemberEO memberEO = aMemberImageEO.getMember();
		memberEO.getMemberImageCollection().remove(aMemberImageEO);

		deleteData(aMemberImageEO);
	}

	/* Member search query */

	@Override
	public BCcMemberSearchQueryEO getMemberSearchQuery(BCcDataId aMemberSearchQueryId, LockMode aLockMode) {
		BCcMemberSearchQueryEO memberSearchQueryEO = resolveData(BCcMemberSearchQueryEO.class, aMemberSearchQueryId, aLockMode);
		return memberSearchQueryEO;
	}

	@Override
	public BCcMemberSearchQueryEO findMemberSearchQuery(String aSearchQuery, BCcDataId aMemberId) {
		BCcgMemberSearchQueryEOMetadata memberSearchQueryMetadata = BCcgMemberSearchQueryEOMetadata.memberSearchQuery;
		HibernateQuery<BCcMemberSearchQueryEO> query = createDetachedQueryFrom(memberSearchQueryMetadata);

		query.where(memberSearchQueryMetadata.member.memberId.eq(aMemberId));
		query.where(memberSearchQueryMetadata.searchQuery.eq(aSearchQuery));

		BCcMemberSearchQueryEO memberSearchQueryEO = findUniqueByQuery(query, false);

		return memberSearchQueryEO;
	}

	@Override
	public BCcMemberSearchQueryEO insertMemberSearchQuery(BCcMemberSearchQueryEO aMemberSearchQueryEO) {

		BCcMemberSearchQueryEO memberSearchQueryEO = insertData(aMemberSearchQueryEO, true);
		memberSearchQueryEO.getMember().getMemberSearchQueryCollection().add(memberSearchQueryEO);

		return memberSearchQueryEO;
	}

	@Override
	public void deleteMemberSearchQuery(BCcMemberSearchQueryEO aMemberSearchQueryEO) {
		BCcMemberEO memberEO = aMemberSearchQueryEO.getMember();
		memberEO.getMemberSearchQueryCollection().remove(aMemberSearchQueryEO);

		deleteData(aMemberSearchQueryEO);
	}

	@Override
	public List<String> getMemberSearchQueryList(String aSearchPattern, Integer aStartIndex, Integer aRecordCount) {
		BCcgMemberSearchQueryEOMetadata memberSearchQueryMetadata = BCcgMemberSearchQueryEOMetadata.memberSearchQuery;
		HibernateQuery<BCcMemberSearchQueryEO> query = createDetachedQueryFrom(memberSearchQueryMetadata);

		if (aSearchPattern != null && aSearchPattern.length() > 0) {
			query.where(memberSearchQueryMetadata.searchQuery.startsWithIgnoreCase(aSearchPattern));
		}

		HibernateQuery<Tuple> usageQuery = query.select(memberSearchQueryMetadata.searchQuery, memberSearchQueryMetadata.usageCount.sum());
		usageQuery.groupBy(memberSearchQueryMetadata.searchQuery);
		usageQuery.orderBy(memberSearchQueryMetadata.usageCount.sum().desc());

		List<Tuple> list = findAll(usageQuery, aStartIndex, aRecordCount);
		List<String> resultList = list.stream().map(t -> t.get(memberSearchQueryMetadata.searchQuery)).collect(Collectors.toList());

		return resultList;
	}

	@Override
	public List<BCcMemberSearchQueryEO> getMemberSearchQueryList(BCcDataId aMemberId, Integer aStartIndex, Integer aRecordCount) {
		BCcgMemberSearchQueryEOMetadata memberSearchQueryMetadata = BCcgMemberSearchQueryEOMetadata.memberSearchQuery;
		HibernateQuery<BCcMemberSearchQueryEO> query = createDetachedQueryFrom(memberSearchQueryMetadata);

		if (aMemberId != null) {
			query.where(memberSearchQueryMetadata.member.memberId.eq(aMemberId));
		}

		query.orderBy(memberSearchQueryMetadata.lastUsageAt.desc());

		List<BCcMemberSearchQueryEO> list = findAll(query, aStartIndex, aRecordCount);

		return list;
	}

	@Override
	public Long getMemberSearchQueryCount(BCcDataId aMemberId) {
		BCcgMemberSearchQueryEOMetadata memberSearchQueryMetadata = BCcgMemberSearchQueryEOMetadata.memberSearchQuery;
		HibernateQuery<BCcMemberSearchQueryEO> query = createDetachedQueryFrom(memberSearchQueryMetadata);

		if (aMemberId != null) {
			query.where(memberSearchQueryMetadata.member.memberId.eq(aMemberId));
		}

		List<Long> countList = findAll(query.select(memberSearchQueryMetadata.searchQuery.countDistinct()));

		return countList.get(0);
	}

}
