/**
 * Payment Term Lead Time Type Detail Dialog Model
 *
 * @author bretislav.kindl
 * @since 04.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTimeType.dialog.PaymentTermLeadTimeTypeDetailDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPaymentTermLeadTimeTypeDetailDialogModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.TITLE
					: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeDetailDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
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
		paymentTermLeadTimeTypeId: null,
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		checkboxIdPrefix: null
	}
});