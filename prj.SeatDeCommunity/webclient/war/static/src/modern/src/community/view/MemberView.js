/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 04.12.2018
 */
Ext.define('SDSC.community.view.MemberView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscMemberView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.MEMBER,

	viewConfigurationUrl: 'member/readMemberViewConfiguration.json'
});