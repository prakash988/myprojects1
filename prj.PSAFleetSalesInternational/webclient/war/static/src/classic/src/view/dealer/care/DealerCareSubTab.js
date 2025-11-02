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
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.utils.BehaviorUtils',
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

	viewModel: { type: 'psafsDealerCareSubTabViewModel' },
	controller: /*  */ 'psafsDealerCareSubTabController',

	title: PSAFS.i18n.text.customer.title.CAREBY,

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
				width: 440,
				height: 160,
				margin: '0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					labelWidth: 100,
					margin: '3 0 0 0'
				}
			},
			items: [
				{
					title: '<strong>' + PSAFS.i18n.text.dealer.care.title.B2B_DEALER_CARE + '</strong>',
					height: 180,
					margin: '10 0 0 0',
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox'
							},
							margin: '10 0 0 0',
							height: 50,
							items: [
								{
									xtype: 'bcRadioGroup',
									metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.salesAreaAssigmentType,
									dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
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
											inputValue: PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.DEFAULT.name,
											margin: '0 0 5 0'
										},
										{
											boxLabel: PSAFS.i18n.text.text.dealer.field.label.MANUALLY_B2B_SALES_AREA,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.MANUALLY.name
										}
									]
								},
								{
									xtype: 'fieldcontainer',
									layout: {
										type: 'vbox',
										align: 'top'
									},
									width: 200,
									height: 60,
									defaults: {
										width: 200,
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
											metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.preferredSalesArea,
											tooltip: PSAFS.i18n.text.dealer.field.tooltip.PREFERREDKAMSALESAREA,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											editable: true,
											hideTrigger: true,
											reference: 'preferredSalesAreaCombo',
											queryMode: 'local',
											minChars: 1,
											matchFieldWidth: false,
											allowBlank: false,
											forceSelection: true,
											listConfig: {
												width: 250
											},
											tpl: Ext.create('Ext.XTemplate',
												'<ul class="x-list-plain"><tpl for=".">',
												'<div class="x-boundlist-item">',
												'<div>{text} &nbsp; {responsibleUserName}</div>',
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
							metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleZoneManagerUserName
						},
						{
							xtype: 'bcCheckBox',
							boxLabel: PSAFS.i18n.text.view.dealer.care.DealerCareSubTab.field.LABEL,
							metadata: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.isScoringToolSupported,
							permissionLevel: PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.isScoringToolSupportedFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							listeners: {
								change: 'onScoringToolSupportedChange'
							}
						}
					]
				}
			]
		}
	]
});