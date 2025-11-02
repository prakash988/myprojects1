/**
 * @author simon.kohout
 * @since 02.04.2019
 */
Ext.define('SDSC.community.view.admin.QuartzJobListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscQuartzJobListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.QUARTZ_JOB_LIST,

	viewConfigurationUrl: 'admin/readQuartzJobViewConfiguration.json'
});