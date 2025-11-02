/**
 * Protocol Base Condition Option Detail Dialog View Model
 *
 * @author bretislav.kindl
 * @since 13.09.2022
 */
Ext.define('PSAFS.view.protocol.condition.option.detail.ProtocolBaseConditionOptionDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBaseConditionOptionDetailDialogViewModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	data: {
		protocolBaseConditionOptionId: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		baseConditionOptionRecord: null
	}
});