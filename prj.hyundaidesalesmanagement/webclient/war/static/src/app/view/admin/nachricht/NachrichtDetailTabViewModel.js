/**
 * nachricht detail tab view model
 *
 * @author Jakub Moravec
 * @since 2.7.2020
 * @abstract
 */
Ext.define('HDSM.view.admin.nachricht.NachrichtDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmNachrichtDetailTabViewModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	data: {
		nachrichtData: null,
		masterTabMode: BC.utils.BehaviorUtils.modes.view
	}
});
