/**
 * Protocol Request Solicitation -> Car Pool Total Count Manual Modification Dialog
 * Dialog uses data from ProtocolRequestSolicitationSubTabModel
 *
 * @author ilja.meleskevic
 * @since 08/11/2023
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolRequestSolicitationCarPoolTotalCountDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarPoolDataOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationDataOTOModel'
	],

	title: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog.TITLE,

	modal: true,
	width: 500,

	form: {
		bindToRecord: 'solicitationData',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: function (btn) {
					btn.up('bcFormDialogWindow').fireEvent('dialogOk');
				},
				formBind: true,
				modeBehavior: null
			}),

			PSAFS.component.Button.createButtonClose({
				handler: function (btn) {
					btn.up('bcFormDialogWindow').destroy();
				},
				modeBehavior: null
			})
		],
		defaults: {
			labelWidth: 250
		},
		items: [
			{
				xtype: 'panel',
				html: '<p style="font-weight: bolder;">' + PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog.HEADERTEXT + '</p>'
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog.originalCarPoolTotalCount.FIELDLABEL,
				metadata: [PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationDataOTOModel.metadata.carPoolData, PSAFS.modelGen.protocol.request.ProtocolRequestCarPoolDataOTOModel.metadata.carPoolTotalCountData,
					PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.originalCarPoolTotalCount],
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
				format: BC.utils.NumberUtils.formats.INTEGER,
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog.carPoolTotalCount.FIELDLABEL,
				metadata: [PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationDataOTOModel.metadata.carPoolData, PSAFS.modelGen.protocol.request.ProtocolRequestCarPoolDataOTOModel.metadata.carPoolTotalCountData,
					PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationCarPoolTotalCountDataOTOModel.metadata.carPoolTotalCount],
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
				format: BC.utils.NumberUtils.formats.INTEGER,
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: PSAFS.i18n.text.view.protocol.detail.request.subTabs.solicitation.dialog.ProtocolRequestSolicitationCarPoolTotalCountDialog.manualCarPoolCount.FIELDLABEL,
				format: BC.utils.NumberUtils.formats.INTEGER,
				allowBlank: false,
				name: 'carPoolData.carPoolTotalCountData.manualCarPoolCount'
			},
		]
	},

});