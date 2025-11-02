/**
 * DealerCareSubTab
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.care.DealerCareSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsDealerCareSubTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerCareDataOTOModel',
		'PSAFS.view.dealer.care.DealerCareSubTabController',
		'PSAFS.view.dealer.care.DealerCareSubTabViewModel'
	],

	viewModel: {
		type: 'psafsDealerCareSubTabViewModel'
	},

	controller: 'psafsDealerCareSubTabController',

	closable: false,
	title: PSAFS.i18n.text.customer.title.CAREBY,
	layout: {
		type: 'fit'
	},

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{dealerCareSlaveTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{editBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'dealerCareData',
			markEditableFields: true,
			bodyPadding: '0 10',
			layout: {
				type: 'vbox'
			},
			defaults: {
				xtype: 'fieldset',
				width: 320,
				height: 160,
				margin: '0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					labelWidth: 100,
					margin: '3 0 0 0',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				}
			},
			items: [
				{
					title: '<strong>' + PSAFS.i18n.text.dealer.care.field.label.KEYACCOUNTMANAGER + '</strong>',
					items: [
						{
							xtype: 'button',
							text: PSAFS.i18n.text.dealer.care.btn.label.GENERATEKAMSALESREPORT,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
							highlight: true,
							iconCls: 'icon-pdf14',
							padding: '3 3 3 3',
							handler: 'onGenerateKAMSalesReport'
						},
						{
							xtype: 'container',
							layout: {
								type: 'hbox'
							},
							margin: '10 0 0 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
							height: 50,
							items: [
								{
									xtype: 'bcRadioGroup',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.kamSalesAreaType,
									dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
									margin: '0 0 15 0',
									columns: 1,
									flex: 1, //width issue fix for IE
									vertical: true,
									anchor: '100%',
									defaults: {
										defaultBindProperty: null,
										height: 15
									},
									listeners: {
										change: 'onKamSalesAreaChange'
									},
									items: [
										{
											boxLabel: PSAFS.i18n.text.common.field.label.SALESAREATYPE_DEFAULT,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name,
											margin: '0 0 5 0'
										},
										{
											boxLabel: PSAFS.i18n.text.common.field.label.SALESAREATYPE_MANUALLY,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaType.constants.MANUALLY.name
										}
									]
								},
								{
									xtype: 'fieldcontainer',
									layout: {
										type: 'vbox',
										align: 'top'
									},
									width: 70,
									height: 60,
									defaults: {
										width: 70,
										height: 12
									},
									items: [
										{
											xtype: 'bcDisplayField',
											margin: '2 0 10 0',
											metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.kamSalesArea,
											renderer: 'keyValueRenderer'
										},
										{
											xtype: 'bcKeyValueCombo',
											editable: true,
											hideTrigger: true,
											reference: 'preferredKamSalesAreaCombo',
											minChars: 3,
											metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.preferredKamSalesArea,
											tooltip: PSAFS.i18n.text.dealer.field.tooltip.PREFERREDKAMSALESAREA,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											queryParam: 'query',
											matchFieldWidth: false,
											allowBlank: false,
											forceSelection: true,
											listConfig: {
												width: 150
											},
											tpl: Ext.create('Ext.XTemplate',
												'<ul class="x-list-plain"><tpl for=".">',
												'<div class="x-boundlist-item">',
												'<div>{text} &nbsp; {responsibleKamUserName}</div>',
												'</div>',
												'</tpl></ul>'
											),
											bind: {
												store: '{kamSalesAreaListStore}',
												modeBehavior: '{preferredKamSalesAreaComboMB}'
											},
											listeners: {
												select: 'onPreferredKamSalesAreaSelect'
											}
										}
									]
								}
							]
						},
						{
							xtype: 'bcDisplayField',
							margin: '15 0 0 0',
							fieldLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
							metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName
						}
					]
				},
				{
					title: '<strong>' + PSAFS.i18n.text.dealer.care.title.B2B_DEALER_CARE + '</strong>',
					height: 140,
					margin: '10 0 0 0',
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox'
							},
							margin: '10 0 0 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
							height: 50,
							items: [
								{
									xtype: 'bcRadioGroup',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.salesAreaType,
									dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
									margin: '0 0 15 0',
									columns: 1,
									flex: 1, //width issue fix for IE
									vertical: true,
									anchor: '100%',
									defaults: {
										defaultBindProperty: null,
										height: 15
									},
									listeners: {
										change: 'onPreferredSalesAreaChange'
									},
									items: [
										{
											boxLabel: PSAFS.i18n.text.text.dealer.field.label.DEFAULT_B2B_SALES_AREA,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name,
											margin: '0 0 5 0'
										},
										{
											boxLabel: PSAFS.i18n.text.text.dealer.field.label.MANUALLY_B2B_SALES_AREA,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaType.constants.MANUALLY.name
										}
									]
								},
								{
									xtype: 'fieldcontainer',
									layout: {
										type: 'vbox',
										align: 'top'
									},
									width: 70,
									height: 60,
									defaults: {
										width: 70,
										height: 12
									},
									items: [
										{
											xtype: 'bcDisplayField',
											margin: '2 0 10 0',
											metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.salesArea,
											renderer: 'keyValueRenderer'
										},
										{
											xtype: 'bcKeyValueCombo',
											editable: true,
											hideTrigger: true,
											reference: 'preferredSalesAreaCombo',
											minChars: 3,
											metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.preferredSalesArea,
											tooltip: PSAFS.i18n.text.dealer.field.tooltip.PREFERREDKAMSALESAREA,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											queryParam: 'query',
											matchFieldWidth: false,
											allowBlank: false,
											forceSelection: true,
											listConfig: {
												width: 150
											},
											tpl: Ext.create('Ext.XTemplate',
												'<ul class="x-list-plain"><tpl for=".">',
												'<div class="x-boundlist-item">',
												'<div>{text} &nbsp; {responsibleB2bUserName}</div>',
												'</div>',
												'</tpl></ul>'
											),
											bind: {
												store: '{salesAreaListStore}',
												modeBehavior: '{preferredSalesAreaComboMB}'
											},
											listeners: {
												select: 'onPreferredSalesAreaSelect'
											}
										}
									]
								}
							]
						},
						{
							xtype: 'bcDisplayField',
							labelWidth: 105,
							margin: '15 0 0 0',
							fieldLabel: PSAFS.i18n.text.common.field.label.B2B_USER,
							metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleSalesAreaB2bUserName
						}
					]
				}
			]
		}
	]
});
