/**
 * Customer Contract Body - Period Split - Dialog
 * - A fragment of {@link PSAFS.view.customer.contract.CustomerContractBody}
 *
 * @author petr.darbujan
 * @since 26.06.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContractBodyPeriodSplitDialog',

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.ComponentConstants'
	],

	title: PSAFS.i18n.text.customer.contract.splitdialog.title.SPLIT,

	hidden: true,

	modal: true,
	modeHolder: true,
	mode: null,

	closable: false,
	closeAction: 'hide',
	width: 520,
	maxHeight: 500,

	/**
	 * @event dialogsave
	 * Fires whenever the user clicks on "Save" button.
	 * @param {PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog} dialog
	 * @param {Date} splitDate
	 */

	/**
	 * @event dialogcancel
	 * Fires whenever the user clicks on "Cancel" button.
	 * @param {PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog} dialog
	 */

	listeners: {
		beforeshow: 'onCustomerContractBodyPeriodSplitDialogBeforeShow'
	},

	form: {
		markEditableFields: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		config: {
			recommendedNewContractPeriodDate: null
		},
		buttons: [
			PSAFS.component.Button.createButtonOk({
				formBind: true,
				disabled: true,
				handler: function () {
					var dialog = this.up('bcFormDialogWindow');
					if (dialog.hasListener('dialogsave')) {
						if (dialog.fireEvent('dialogsave', dialog, dialog.down('bcDateField').getValue())) {
							dialog.hide();
						}
					} else {
						dialog.hide();
					}
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: function () {
					var dialog = this.up('bcFormDialogWindow');

					if (dialog.hasListener('dialogcancel')) {
						dialog.fireEvent('dialogcancel', dialog);
					}
					dialog.hide();
				}
			})],

		fieldDefaults: {
			labelWidth: 120
		},
		items: [
			{
				xtype: 'box',
				margin: '0 0 10 0',
				flex: 1,
				html: PSAFS.i18n.text.customer.contract.msg.PERIODWILLBECHANGED
			},
			{
				xtype: 'bcDateField',
				maxWidth: 200,
				labelWidth: 70,
				allowBlank: false,
				fieldLabel: PSAFS.i18n.text.common.field.label.VALIDSINCE,
				listeners: {
					change: function (cmp, newValue, oldValue) {
						var vm = cmp.lookupViewModel(),
							/** @type {PSAFS.customer.contract.CustomerContractBonusOTO} */
							contractBonus = vm.get('contractBonus'),
							recommendedDate = Ext.isString(contractBonus.recommendedNewContractPeriodDate)
								? Ext.Date.parse(contractBonus.recommendedNewContractPeriodDate, BC.utils.ComponentConstants.dateFormat.dateTime)
								: contractBonus.recommendedNewContractPeriodDate;


						if (!Ext.isEmpty(newValue) && cmp.isValid()) {
							if (newValue.getTime() < recommendedDate.getTime()) {
								cmp.lookupController().resolveContractBonusCarApplicationOverlapping(null, function () {
									cmp.setValue(oldValue);
								});
							}
						}

					}
				}
			},
			{
				xtype: 'bcDisplayField',
				padding: 0,
				style: 'color : #333',
				cls: 'no-padding',
				fieldLabel: ''
			}
		]
	}
});