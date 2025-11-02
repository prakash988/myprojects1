/**
 *
 * @author simon.kohout
 * @since 17.04.2019
 */
Ext.define('SDSC.community.widgets.admin.QuartzJobDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscQuartzJobDialogViewModel',

	stores: {},

	data: {
		quartzJobId: null,
		quartzJobDetailRecord: null
	}
});