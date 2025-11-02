/**
 * Haendler - Basisdaten subtab
 *
 * @author jakub.moravec
 * @since 10.08.2020
 */
Ext.define('HDSM.view.haendler.detail.basisdaten.BasisdatenSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmBasisdatenSubTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel',
		'HDSM.view.haendler.detail.basisdaten.BasisdatenSubTabController',
		'HDSM.view.haendler.detail.basisdaten.BasisdatenSubTabViewModel'
	],

	controller: 'hdsmBasisdatenSubTabController',
	viewModel: {
		type: 'hdsmBasisdatenSubTabViewModel'
	},

	listeners: {
		render: 'onRefresh'
	},

	title: HDSM.i18n.text.BASISDATEN,

	items: [{
		xtype: 'bcFormPanel',
		bodyStyle: 'background: white',
		layout: 'hbox',
		bindToRecord: 'basisdatenData',
		items: [{
			xtype: 'container',
			layout: {
				type: 'vbox',
			},
			defaults: {
				xtype: 'bcDisplayField',
				labelWidth: 145,
				minWidth: 500,
				minHeight: 25,
				style: 'text-overflow: ellipsis; overflow: hidden;',
				tooltip: true,
				flex: 1
			},
			items: [
				{
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.HANDLERART,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.haendlerArt
				}, {
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.SAP_NUMMER,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.sapNummer
				}, {
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.NAME_1,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.haendlerName
				}, {
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.NAME_2,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.haendlerName2
				}, {
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.NAME_3,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.haendlerName3
				}, {
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.ORT,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.haendlerOrt
				},
			]
		}, {
			xtype: 'container',
			layout: {
				type: 'vbox',
			},
			defaults: {
				xtype: 'bcDisplayField',
				labelWidth: 145,
				minHeight: 25,
				style: 'text-overflow: ellipsis; overflow: hidden;',
				tooltip: true,
				flex: 1
			},
			items: [
				{
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.SALES_EROFFNUNG,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.salesEroffnung
				}, {
					xtype: 'bcDisplayField',
					fieldLabel: HDSM.i18n.text.SALES_KUNDIGUNG,
					metadata: HDSM.modelGen.haendler.HaendlerDetailBasisdatenOTOModel.metadata.salesKuendigung
				}
			]
		}]
	}]
});
