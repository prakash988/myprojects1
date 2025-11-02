/**
 * CustomerSubsidiaryDetail Dialog
 *
 * @author adam.dressler
 * @since 06.02.2018
 */
Ext.define('PSAFS.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerSubsidiaryDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.ComboBox',
		'BC.component.form.DateField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel',
		'PSAFS.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialogController',
		'PSAFS.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialogViewModel'
	],

	viewModel: { type: 'psafsCustomerSubsidiaryDetailDialogViewModel' },
	controller: /*  */ 'psafsCustomerSubsidiaryDetailDialogController',

	title: PSAFS.i18n.text.customer.subsidiary.detail.CustomerSubsidiaryDetailDialog.TITLE,

	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},

	modal: true,
	modeHolder: true,
	//width: 800,

	listeners: {
		resize: function () {
			this.center();
		}
	},

	form: {
		bindToRecord: 'subsidiaryDetail',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind: {
					permissionLevel: '{subsidiaryDetail.' + PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel.metadata.customerSubsidiaryDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					permissionLevel: '{subsidiaryDetail.' + PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel.metadata.customerSubsidiaryModificationPermissionLevel.name + '}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],

		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				minWidth: 350,
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						flex: 1,
						defaults: {
							xtype: 'bcDateField',
							labelWidth: 100
						},

						items: [
							{
								fieldLabel: PSAFS.i18n.text.customerSubsidiaryDetailDialog.dateField.label.VALIDSINCE,
								metadata: PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel.metadata.validSince,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								bind: {
									maxValue: '{subsidiaryDetail.validUntil}'
								},
								listeners: {
									change: 'onValidPeriodChange'
								},
								margin: '0 0 5 0',
							},
							{
								fieldLabel: PSAFS.i18n.text.customerSubsidiaryDetailDialog.dateField.label.VALIDUNTIL,
								metadata: PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel.metadata.validUntil,
								permissionLevel: PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel.metadata.viewValidUntilPermissionLevel,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								bind: {
									minValue: '{subsidiaryDetail.validSince}'
								},
								listeners: {
									change: 'onValidPeriodChange'
								},
							}
						]
					},
					{
						xtype: 'fieldset',
						margin: '0 0 0 5',
						width: 500,
						height: 55,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
						items: [
							{
								xtype: 'box',
								html: PSAFS.i18n.text.customerSubsidiaryDetailDialog.fieldset.TEXT
							}
						]
					}
				]
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.customer.title.CUSTOMER,
				metadata: PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryDetailOTOModel.metadata.subsidiary,
				emptyText: PSAFS.i18n.keys.customer.finding.text.EMPTYTEXT,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForCreateOnly,
				reference: 'subsidiaryCombo',
				defaultBindProperty: 'selection',
				forceSelection: true,
				searchSupport: true,
				labelWidth: 100,
				minChars: 3,
				flex: 1,
				allowBlank: false,
				queryParam: 'query',
				tpl: Ext.create('Ext.XTemplate',
					'<ul class="x-list-plain"><tpl for=".">',
					'<li role="option" class="x-boundlist-item',
					'<tpl if="!selectable">',
					' x-item-disabled',
					'</tpl>',
					'">',

					'<div style="display: inline-block;width: 300px">{text}</div>',
					'<tpl if="slaveCustomerCode">',
					'<div style="display: inline-block;width: 100px"><i>' + PSAFS.i18n.text.customer.subsidiary.customerSubsidiaryDetailDialog.PARENT_OF + ': </i></div>',
					'<div style="display: inline-block;width: 100px"><i>{slaveCustomerCode}</i></div>',
					'<div style="display: inline-block"><i>{slaveCustomerLegalName}</i></div>',
					'</tpl>',
					'<tpl if="masterCustomerCode">',
					'<div style="display: inline-block;width: 100px"><i>' + PSAFS.i18n.text.customer.subsidiary.customerSubsidiaryDetailDialog.SUBSIDIARY_OF + ':</i></div>',
					'<div style="display: inline-block;width: 100px"><i>{masterCustomerCode}</i></div>',
					'<div style="display: inline-block"><i>{masterCustomerLegalName}</i></div>',
					'</tpl>',

					'</li>',
					'</tpl></ul>'
				),
				bind: {
					store: '{customerStore}',
					// disabled: '{dialogCustomerComboBoxDisabled}',
					//selection: '{customerRelation}'
				}
			}
		]
	},

	initDialog: function (customerSubsidiaryId, mode) {
		const vm = this.getViewModel();

		vm.set('dialogMode', mode);
		vm.set('customerSubsidiaryId', customerSubsidiaryId);

		this.show();
		this.lookupController().onRefresh();
	},


});