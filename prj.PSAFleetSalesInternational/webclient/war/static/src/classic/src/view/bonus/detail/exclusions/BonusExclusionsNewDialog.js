/**
 * Bonus Recipient New Dialog
 *
 * @author jakub.moravec
 * @since 11-08-2021
 */
Ext.define('PSAFS.view.bonus.detail.exclusions.BonusExclusionsNewDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBonusExclusionsNewDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.TextField',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	dialogType: PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER_SUBSIDIARY.name,

	resetOnShow: true,
	modal: true,
	width: 730,

	form: {
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: function (b) {
					this.up('bcDialogWindow').fireEvent('addExclusion');
				},
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: function (button) {
					this.up('bcDialogWindow').hide();
				},
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				defaultBindProperty: 'selection',
				itemId: 'customerCombo',
				hidden: true,
				editable: true,
				forceSelection: true,
				flex: 1,
				allowBlank: false,
				minChars: 3,
				queryCaching: false,
				bind: {
					selection: '{selectedExclusion}',
					store: '{dialogComboStore}'
				},
				tpl: Ext.create('Ext.XTemplate',
					'<tpl for=".">',
					'<div class="x-boundlist-item" style="margin:3px 0;border-bottom:1px solid #f0f0f0;">',
					'<table width="380">' +
					'<td width="150">{text}</td><td width="330">{customerLegalName}</td><td width="200">{customerNationalIdent}</td></tr></table></div>',
					'</tpl>'
				)
			},
			{
				xtype: 'bcComboBox',
				defaultBindProperty: 'selection',
				itemId: 'carModelCombo',
				hidden: true,
				editable: true,
				forceSelection: true,
				flex: 1,
				allowBlank: false,
				minChars: 3,
				queryCaching: false,
				bind: {
					selection: '{selectedExclusion}',
					store: '{dialogComboStore}'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.view.bonus.detail.exclusions.BonusExclusionsNewDialog.field.DESCRIPTION,
				bind: {
					value: '{exclusionDescription}',
				},
			}
		]
	},

	dialogInit: function () {
		const vm = this.lookupViewModel(),
			dialogComboStore = vm.getStore('dialogComboStore'),
			carModelCombo = this.down('#carModelCombo'),
			customerCombo = this.down('#customerCombo');

		let activeCombo,
			inactiveCombo;

		dialogComboStore.removeAll();

		if (this.dialogType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER_SUBSIDIARY.name) {
			this.setTitle(PSAFS.i18n.text.view.bonus.detail.exclusions.BonusExclusionsNewDialog.field.SELECTSUBSIDIARY);
			dialogComboStore.getProxy().url = 'bonus/readCustomerSubsidiaries.json';
			activeCombo = customerCombo;
			inactiveCombo = carModelCombo;
		} else if (this.dialogType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CAR_MODEL.name) {
			this.setTitle(PSAFS.i18n.text.view.bonus.detail.exclusions.BonusExclusionsNewDialog.field.SELECTMODEL);
			dialogComboStore.getProxy().url = 'bonus/readCarModels.json';
			activeCombo = carModelCombo;
			inactiveCombo = customerCombo;
		} else if (this.dialogType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.LEASER.name) {
			this.setTitle(PSAFS.i18n.text.view.bonus.detail.exclusions.BonusExclusionsNewDialog.field.SELECTLEASER);
			dialogComboStore.getProxy().url = 'bonus/readLeasers.json';
			activeCombo = customerCombo;
			inactiveCombo = carModelCombo;
		} else if (this.dialogType === PSAFS.EnumMetadata.bonus.BonusExclusionConditionType.constants.CUSTOMER.name) {
			this.setTitle(PSAFS.i18n.text.view.bonus.detail.exclusions.BonusExclusionsNewDialog.field.SELECTCUSTOMER);
			dialogComboStore.getProxy().url = 'bonus/readCustomerForExclusion.json';
			activeCombo = customerCombo;
			inactiveCombo = carModelCombo;
		}

		activeCombo.show();
		inactiveCombo.hide();

		activeCombo.setFieldLabel(this.getTitle());

		return this;
	}
});