/**
 * Payment Term Lead Time Detail Dialog Model
 *
 * @author bretislav.kindl
 * @since 14.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPaymentTermLeadTimeDetailDialogModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils'
	],

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.TITLE
					: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeDetailDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		},

		checkboxDisabled: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view;
			}
		}
	},

	data: {
		paymentTermLeadTimeId: null,
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		checkboxIdPrefix: null
	}
});