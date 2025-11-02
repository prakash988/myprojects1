/**
 * Manual Assign Car Model Dialog
 *
 * @author priyanka.khatawate
 * @since 23-11-2020
 */
Ext.define('PSAFS.component.protocol.ManualAssignCarModelDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsManualAssignCarModelDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.protocol.ManualAssignCarModelDialogController',
		'PSAFS.component.protocol.ManualAssignCarModelDialogViewModel',
		'PSAFS.i18n'
	],

	viewModel: { type: 'psafsManualAssignCarModelDialogViewModel' },
	controller: 'psafsManualAssignCarModelDialogController',


	width: 600,
	height: 170,
	title: PSAFS.i18n.text.customer.contract.dialog.title.ASSIGN_CAR_MODEL,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	resetOnShow: true,

	listeners: {
		show: 'onAssignProtocolCarModelDlgShow'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onAssignCarModel',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCarModelAssignDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			margin: '5 0 0 0',
			labelWidth: 140
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				emptyText: PSAFS.i18n.text.customer.contract.dialog.text.ASSIGN_MODEL_EMPTY_TEXT,
				editable: true,
				hideTrigger: true,
				width: 390,
				minChars: 1,
				allowBlank: false,
				enableKeyEvents: true,
				forceSelection: true,
				queryParam: 'searchPattern',
				bind: {
					store: '{protocolCarModelStore}',
					selection: '{selectedProtocolCarModel}'
				},
				listeners: {
					'beforeselect': function (combo, record, index) {
						return record.get('selectable');
					}
				},
				tpl: Ext.create('Ext.XTemplate',
					'<tpl for=".">',
					'<tpl if="selectable">',
					'<div class="x-boundlist-item" style="margin:7px 0px;border-bottom:1px solid #f0f0f0;">',
					'  <tpl else>',
					'<div class="x-boundlist-item x-item-disabled" style="margin:7px 0px;border-bottom:1px solid #f0f0f0;">',
					'  </tpl>',
					'<table width="540">' +
					'<tpl if="selectable">',
					'<tr>',
					'<tpl else>',
					'<tr style="color:#ccc;">' +
					'</tpl>',
					'<td width="300">{carModelName}</td><td width="70" align="center">{[this.formatDiscount(values.defaultDiscount)]}</td>' +
					'<td width="80" align="right">{[this.formatDate(values.validSince)]}</td><td width="80" align="right">{[this.formatDate(values.validUntil)]}</td></tr></table></div>',
					'</tpl>'
					, {
						formatDate: function (date) {
							return BC.utils.DateUtils.formatDate(date, BC.utils.DateUtils.formats.DATE_ONLY)
						},
						formatDiscount: function (discount) {
							return discount ? BC.utils.CommonUtils.numberFormat(discount, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) : '';
						}
					}),
			},
			{
				xtype: 'box',
				html: PSAFS.i18n.text.protocol.carmodel.dialog.warning.CARMODELMAXCOUNTLIMIT,
			}
		]
	}
});