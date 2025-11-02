/**
 * MassModificationInternalCommentDialog Model
 *
 * @author bretislav.kindl
 * @since 17.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.internalComment.MassModificationInternalCommentDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsMassModificationInternalCommentDialogModel',

	requires: [
		'BC.utils.BehaviorUtils'
	],

	stores: {},

	data: {
		internalCommentData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});