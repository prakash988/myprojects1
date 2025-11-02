package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;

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

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageEmailNotificationType;
import com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageEmailNotificationTypeEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzEmailBenachrichtEO}
 * </p>
 * <p>
 * Description: * Description: Table holds data about the email notifications that should be sent to
 *   users in one summary email instead of the immediate emails that are sent to other users after
 *   some event in the Kulanz module (e.g. Kulanz gets the status "Freigegegeben"). It can happen that
 *   the user gets a different email address after some time. The un-sent notifications will stay in
 *   this table. If you see some old records in this table, don't hesitate do delete them.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth,valappil
 * @date 22-08-2023 11:23
 */
@Entity
@Table(name = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ENTITY_NAME)
public class BCcKulanzEmailBenachrichtEO extends BCcCommonPersistentEO implements Serializable {


	@Id
	@Column(name = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ_EMAIL_BENACHRICHT__NAME)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Nullable(value = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ_EMAIL_BENACHRICHT__NULLABLE)
	private Long idKulanzEmailBenachricht;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@Column(name = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NULLABLE)
	@Size(max = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__LENGTH)
	private String email;

	@Column(name = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.BENACHRICHTIGUNG_TYP__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.BENACHRICHTIGUNG_TYP__NULLABLE)
	@Type(type = BCcAnfrageEmailNotificationTypeEnumUserType.PATH)
	private BCnAnfrageEmailNotificationType benachrichtigungTyp;

	@Override
	protected Object getBusinessKey() {
		return null;
	}

	/**
	 * @return the idKulanzEmailBenachricht
	 */
	public Long getIdKulanzEmailBenachricht() {
		return idKulanzEmailBenachricht;
	}

	/**
	 * @return the kulanz
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	/**
	 * @param aKulanz the kulanz
	 */
	public void setKulanz(BCcKulanzEO aKulanz) {
		kulanz = aKulanz;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	/**
	 * @return the benachrichtigungTyp
	 */
	public BCnAnfrageEmailNotificationType getBenachrichtigungTyp() {
		return benachrichtigungTyp;
	}

	/**
	 * @param aBenachrichtigungTyp the benachrichtigungTyp
	 */
	public void setBenachrichtigungTyp(BCnAnfrageEmailNotificationType aBenachrichtigungTyp) {
		benachrichtigungTyp = aBenachrichtigungTyp;
	}
}
