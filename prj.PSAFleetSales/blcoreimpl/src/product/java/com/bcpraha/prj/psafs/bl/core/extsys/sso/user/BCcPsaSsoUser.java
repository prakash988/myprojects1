package com.bcpraha.prj.psafs.bl.core.extsys.sso.user;

/**
 * <p>
 * Title: {@link BCcPsaSsoUser}
 * </p>
 * <p>
 * Description: PSA SSO user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 12. 12. 2013 10:33:52
 * @version $Rev$
 */
public class BCcPsaSsoUser implements BCiPsaSsoUser {

	private String id;
	private String name;
	private String vorname;
	private String rrdi;

	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public String getVorname() {
		return this.vorname;
	}

	@Override
	public String getRrdi() {
		return this.rrdi;
	}

	/**
	 * @param aId id to set
	 */
	public void setId(String aId) {
		this.id = aId;
	}

	/**
	 * @param aName name to set
	 */
	public void setName(String aName) {
		this.name = aName;
	}

	/**
	 * @param aVorname first name to set
	 */
	public void setVorname(String aVorname) {
		this.vorname = aVorname;
	}

	/**
	 * @param aRrdi rrdi to set
	 */
	public void setRrdi(String aRrdi) {
		this.rrdi = aRrdi;
	}

	@Override
	public String toString() {
		return "id = \"" + this.id + "\", name = \"" + this.name + "\", vorname = \"" + this.vorname + "\", rrdi = \"" + this.rrdi + "\"";
	}
}
