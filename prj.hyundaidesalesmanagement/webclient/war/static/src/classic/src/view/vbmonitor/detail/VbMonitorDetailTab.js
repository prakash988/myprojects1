/**
 * Vb Monitor detail tab view
 *
 * @author solan
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.detail.VbMonitorDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmVbMonitorDetailTab',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'Ext.container.Container',
		'Ext.button.Button',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.component.Button',
		'HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel',
		'HDSM.view.vbmonitor.detail.VbMonitorDetailTabController',
		'HDSM.view.vbmonitor.detail.VbMonitorDetailTabViewModel'
	],

	uses: [
		'HDSM.view.planer.detail.PlanerJvzEinstufungDialog',
		'HDSM.view.planer.detail.PlanerJvzEinstufungHistorieDialog',
		'HDSM.view.vbmonitor.detail.VbMonitorDetailBody'
		// 'HDSM.view.planer.detail.PlanerAusnahmegenehmigungDialog'
	],


	controller: 'hdsmVbMonitorDetailTabController',
	viewModel: {
		type: 'hdsmVbMonitorDetailTabViewModel'
	},

	listeners: {
		render: 'onRender',
	},

	title: HDSM.i18n.text.BONUS_XXXX,
	bind: {
		title: HDSM.i18n.text.BONUS + '-' + '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}'
	},

	lazyItems: [
		{
			xtype: 'hdsmVbMonitorDetailBody',
			lazyConfigName: 'detail',
			flex: 1
		}
	],

	config: {
		planerType: null,
		preselectedJahr: null
	},

	/**
	 * @private
	 */
	planerJvzEinstufungDialog: null,

	getPlanerJvzEinstufungDialog() {
		if (!this.planerJvzEinstufungDialog || this.planerJvzEinstufungDialog.isDestroyed) {
			this.planerJvzEinstufungDialog = this.add(this.planerJvzEinstufungDialogConfig);
		}
		return this.planerJvzEinstufungDialog;
	},
	/**
	 * @private
	 */
	planerJvzEinstufungDialogConfig: { xtype: 'hdsmPlanerJvzEinstufungDialog' },

	/**
	 * @private
	 */
	planerJvzEinstufungHistorieDialog: null,

	getPlanerJvzEinstufungHistorieDialog() {
		if (!this.planerJvzEinstufungHistorieDialog || this.planerJvzEinstufungHistorieDialog.isDestroyed) {
			this.planerJvzEinstufungHistorieDialog = this.add(this.planerJvzEinstufungHistorieDialogConfig);
		}
		return this.planerJvzEinstufungHistorieDialog;
	},
	/**
	 * @private
	 */
	planerJvzEinstufungHistorieDialogConfig: { xtype: 'hdsmPlanerJvzEinstufungHistorieDialog' },

	/**
	 * @private
	 */
	planerAusnahmegenehmigungDialog: null,

	getPlanerAusnahmegenehmigungDialog() {
		if (!this.planerAusnahmegenehmigungDialog || this.planerAusnahmegenehmigungDialog.isDestroyed) {
			this.planerAusnahmegenehmigungDialog = this.add(this.planerJAusnahmegenehmigungDialogConfig);
		}
		return this.planerAusnahmegenehmigungDialog;
	},
	// /**
	//  * @private
	//  */
	// planerJAusnahmegenehmigungDialogConfig: { xtype: 'hdsmPlanerAusnahmegenehmigungDialog' },
	// bbar: [
	// 	'->',
	// 	HDSM.component.Button.createButtonNew({
	// 		width: 200,
	// 		text: HDSM.i18n.text.lw.field.label.AUSNAHMEGENEHMIGUNG,
	// 		// handler: 'onClickAusnahmegenehmigung',
	// 		bind: {
	// 			behavior: '{ausnahmegenehmigungButtonBehavior}',
	// 		}
	// 	})
	// ],

	cls: 'header-menu-detail',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	items: [{
		xtype: 'bcFormPanel',
		layout: 'hbox',
		bindToRecord: 'haendlerHeaderData',
		defaults: {
			xtype: 'container',
			layout: 'vbox',
			margin: '0 10 0 0',
		},
		items: [
			{
				flex: 1,
				items: [
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 110,
								fieldLabel: HDSM.i18n.text.lw.field.label.HAENDLER,
								 metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer
							},
							{
								xtype: 'bcDisplayField',
								value: '/',
								excludeForm: true
							},
							{
								xtype: 'bcDisplayField',
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerName
							}
						]
					},
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 110,
								fieldLabel: HDSM.i18n.text.lw.field.label.HAENDLERGRUPPE,
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerGrpNummer
							}, {
								xtype: 'bcDisplayField',
								value: '/',
								excludeForm: true
							}, {
								xtype: 'bcDisplayField',
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.haendlerGrpName
							}
						]
					},
					{
						layout: 'hbox',
						height: 20,
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: 110,
								fieldLabel: HDSM.i18n.text.lw.field.label.DISTRIKT,
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.distriktCode

							}
						]
					}
				]
			},
			{
				defaults: {
					xtype: 'bcDisplayField',
				},
				flex: 1,
				cls: 'header-not-last-row',
				height: 20,
				items: [{
					value: '<a class="fa fa-user"></a>' + "  "
						+ HDSM.i18n.text.lw.field.label.MESSUNG_FUER_EINZELSTANDORT,
					bind: {
						hidden: '{!isHdlGruppeHidden}',
						tooltip: HDSM.i18n.text.text.lw.field.label.MESSUNG_FUER_STANDORT_TOOLTIP
							+ '<br /> {haendlerInfoSingle}'
					},
					excludeForm: true
				}, {
					value: '<a class="fa fa-users"></a>' + " " +
						HDSM.i18n.text.lw.field.label.MESSUNG_FUER_HAENDLERGRUPPE,
					bind: {
						hidden: '{isHdlGruppeHidden}',
						tooltip: HDSM.i18n.text.text.lw.field.label.MESSUNG_FUER_HAENDLERGRUPPE_TOOLTIP
							+ '<br /> {haendlerInfoGruppe}'
					},
					excludeForm: true
				}]
			},
			{
				flex: 1,
				items: [
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						defaults: {
							labelWidth: 125
						},
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: HDSM.i18n.text.lw.field.label.PLANUNGSJAHR,
								excludeForm: true
							},
							{
								xtype: 'bcComboBox',
								width: 80,
								cls: 'header-menu-detail-combo-box',
								defaultBindProperty: null,
								displayField: 'id',
								queryMode: 'local',
								forceSelection: true,
								editable: false,
								bind: {
									store: '{jahreStore}',
									value: '{jahr}'
								},
								listeners: {
									select: 'onRefresh'
								}
							}]
					},
					{
						layout: 'hbox',
						cls: 'header-not-last-row',
						height: 20,
						defaults: {
							labelWidth: 125
						},
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: HDSM.i18n.text.lw.field.label.JVZ,
								excludeForm: true
							},
							{
								xtype: 'bcDisplayField',
								metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvz
							}
						]
					},
					{
						layout: 'hbox',
						height: 20,
						defaults: {
							labelWidth: 125
						},
						items:
							[
								{
									xtype: 'bcDisplayField',
									fieldLabel: HDSM.i18n.text.JVZ_EINSTUFUNG_VB1,
									excludeForm: true
								},
								{
									xtype: 'bcDisplayField',
									metadata: HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.jvzEinstufungVb,
									margin: '0 10 0 0',
								},
								{
									xtype: 'button',
									margin: '-2 10 0 0',
									iconCls: 'fa fa-pencil',
									cls: 'icon-jvz',
									tooltip: HDSM.i18n.text.lw.field.label.JVZ_EINSTUFUNG_AENDERN,
									listeners: {
										click: 'onClickJVZ'
									},
									bind: {
										behavior: '{jvzBehavior}'
									},
								},
								{
									xtype: 'button',
									margin: '-2 0 0 0',
									iconCls: 'fa fa-eye',
									cls: 'icon-jvz',
									tooltip: HDSM.i18n.text.lw.field.label.JVZ_EINSTUFUNG_HISTORIE_ANZEIGEN,
									listeners: {
										click: 'onClickHistorie'
									},
									bind: {
										behavior: '{jvzHistorieBehavior}'
									}
								}
							]
					},
				]
			}
		]

	}]
});