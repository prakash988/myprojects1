/**
 * Customer sales area dialog
 *
 * @author simon.kohout
 * @since 07.12.2020
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerSalesAreaDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerSalesAreaDialog',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.utils.CommonUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel',
		'PSAFS.view.customer.care.utils.CustomerSalesAreaDialogController',
		'PSAFS.view.customer.care.utils.CustomerSalesAreaDialogViewModel'
	],


	/**
	 * @event datachanged
	 * @param {PSAFS.customer.CustomerSalesAreaItemOTO} arg
	 */

	controller: 'psafsCustomerSalesAreaDialogController',
	viewModel: {
		type: 'psafsCustomerSalesAreaDialogViewModel'
	},

	openNewSalesArea: function (excludedMarketMandantIds) {
		this.lookupController().openNewSalesArea(excludedMarketMandantIds);
	},

	openSalesArea: function (record, excludedMarketMandantIds) {
		this.lookupController().openSalesArea(record, excludedMarketMandantIds);
	},

	title: PSAFS.i18n.text.OWNER,
	width: 500,
	height: 260,
	modal: true,
	validateOnShow: true,
	modeHolder: true,
	bind: {
		mode: '{salesAreaDlgMode}'
	},
	form: {
		bindToRecord: 'salesAreaData',
		requiredFieldMarker: '',
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: 'onSalesAreaModification',
				disabled: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onSalesAreaModificationCancel'
			})],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		height: 55,
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.BRAND,
				metadata: PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.mandant,
				forceSelection: true,
				editable: false,
				allowBlank: false,
				margin: '0 0 20 0',
				defaultBindProperty: null,
				bind: {
					store: '{mandantStore}',
					modeBehavior: '{mandantComboMB}',
					selection: '{mandantSelection}'
				},
				listeners: {
					select: 'onMandantSelect'
				}
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				hidden: true,
				bind: {
					hidden: '{salesAreaDataHidden}'
				},
				items: [{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					defaults: {
						labelWidth: 120
					},
					items: [{
						xtype: 'bcRadioGroup',
						metadata: PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.assigmentType,
						dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
						margin: '0 0 15 0',
						columns: 1,
						flex: 1, //width issue fix for IE
						vertical: true,
						anchor: '100%',
						defaults: {
							height: 15,
							defaultBindProperty: null
						},
						listeners: {
							change: 'onSalesAreaTypeChange'
						},
						defaultBindProperty: null,
						bind: {
							value: '{salesAreaAssigmentType}'
						},
						items: [
							{
								boxLabel: PSAFS.i18n.text.view.customer.care.utils.CustomerSalesAreaDialog.label.DEFAULT_ASSIGNMENT_TYPE,
								inputValue: PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.DEFAULT.name,
								margin: '0 0 5 0',
								checked: true,
								bind: {
									behavior: '{salesAreaSelectionBehavior}'
								}
							},
							{
								boxLabel: PSAFS.i18n.text.view.customer.care.utils.CustomerSalesAreaDialog.label.MANUAL_ASSIGNMENT_TYPE,
								inputValue: PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.MANUALLY.name,
								bind: {
									behavior: '{preferredSalesAreaSelectionBehavior}'
								}
							}
						]
					},
						{
							xtype: 'fieldcontainer',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 220,
							height: 55,
							defaults: {
								width: 220,
								height: 12,
							},
							items: [
								{
									xtype: 'psafsFormDisplayField',
									margin: '2 0 10 0',
									metadata: PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.salesArea,
									renderer: BC.utils.CommonUtils.keyValueItemRenderer(),
									bind: {
										behavior: '{salesAreaSelectionBehavior}'
									}
								},
								{
									xtype: 'bcKeyValueCombo',
									metadata: PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.preferredSalesArea,
									matchFieldWidth: false,
									allowBlank: false,
									disabled: true,
									editable: true,
									forceSelection: true,
									hideTrigger: true,
									queryCaching: false,
									queryParam: 'query',
									minChars: 2,
									validateBlank: true,
									listConfig: {
										width: 250
									},

									tpl: Ext.create('Ext.XTemplate',
										'<tpl for=".">',
										'<div class="x-boundlist-item" style="border-bottom:1px solid #f0f0f0;">',
										'<div>{text} &nbsp; {responsibleUserName}</div>',
										'</div>',
										'</tpl>'
									),
									bind: {
										store: '{salesAreaAssigmentStore}',
										disabled: '{preferredSalesAreaDisabled}',
										hidden: '{preferredSalesAreaHidden}',
										value: {
											bindTo: '{salesAreaData.' + PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.preferredSalesArea.name + '}',
											deep: true
										},
										//selection: '{selectedPreferredSalesArea}'
									},
									listeners: {
										select: 'onPreferredSalesAreaSelect'
									}
								}
							]
						}]
				},
					{
						xtype: 'psafsFormDisplayField',
						reference: 'kamDisplayField',
						labelWidth: 120,
						fieldLabel: PSAFS.i18n.text.view.customer.care.utils.CustomerSalesAreaDialog.label.ZONEMANAGER,
						metadata: PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.responsibleUserName,
						//defaultBindProperty: null
					}]
			}
		]
	}
});