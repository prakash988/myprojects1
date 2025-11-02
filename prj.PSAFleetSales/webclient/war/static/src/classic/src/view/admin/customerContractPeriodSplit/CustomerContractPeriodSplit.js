/**
 * Split Customer contract period
 *
 * @author Vivek
 * @since 09-10-2019
 */
Ext.define('PSAFS.view.admin.customerContractPeriodSplit.CustomerContractPeriodSplit', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContractPeriodSplit',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.utils.MandantUtils',
		'PSAFS.view.admin.customerContractPeriodSplit.CustomerContractPeriodSplitController',
		'PSAFS.view.admin.customerContractPeriodSplit.CustomerContractPeriodSplitViewModel'
	],
	title: BC.i18n.text.common.dlg.confirm.TITLE,

	viewModel: { type: 'psafsCustomerContractPeriodSplitViewModel' },
	controller: 'psafsCustomerContractPeriodSplitController',
	width: 500,
	height: 300,
	cls: ' psafs-portlet ' + PSAFS.utils.MandantUtils.getMandantUI('psafs-portlet-', BC.userContext),
	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: 'onContractPeriodSplitOkClick',
				formBind: true,
				text: PSAFS.i18n.text.STARTEN,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: null,
				text: PSAFS.i18n.text.SCHLIESEN,
				handler: 'onContractPeriodSplitCancelClick',
				iconCls: 'fa fa-times'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 125
		},
		items: [
			{
				xtype: 'box',
				height: 50,
				bind: {
					html: Ext.String.format(PSAFS.i18n.text.admin.msg.SPLITCUSTOMERCONTRACTCONDITIONCONFIRMATION, '{contractPeriodCount}')
				}
			},
			{
				xtype: 'bcComboBox',
				fieldLabel: PSAFS.i18n.text.VEREINBARUNGSTYP,
				editable: false,
				allowBlank: true,
				queryParam: 'query',
				bind: {
					store: '{contractTypeStore}',
					selection: '{contractTypeSelection}'
				},
				listeners: {
					select: 'getContractPeriodCount'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.SPLIT_STRATEGY,
				enumName: PSAFS.EnumMetadata.customer.CustomerContractPeriodSplitStrategyType.systemName,
				editable: false,
				allowBlank: false,
				bind: {
					selection: '{contractPeriodSplitStrategySelection}'
				}
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.CAR_MODEL_MAPPING,
				bind: {
					value: '{CarModelMappingText}'
				}
			}
		]
	},
	listeners: {
		render: 'onRender'
	}
});
