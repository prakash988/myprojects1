/**
 * Table for jvz-stufe
 *
 * @author solan
 * @since 09-Apr-19
 */
Ext.define('HDSM.view.vbmonitor.detail.einstufung.VbMonitorJvzStufeTable', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.hdsmVbMonitorJvzStufeTable',
	requires: [
		'BC.component.form.DisplayField',
		'BC.i18n',
		'Ext.form.FieldSet',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.layout.Fit',
		'HDSM.i18n'
	],

	uses: [
		'HDSM.view.vbmonitor.detail.einstufung.VbMonitorJvz',
	],

	cls: 'field-set-background',
	reference: 'jvzFieldset',
	items: [],
	listeners: {
		drawTable: function (fieldset, rowCount) {
			const CELL_WIDTH = 120;
			const ARROW_WIDTH = 240;
			const HEADER_HEIGHT = 75;
			const CELL_HEIGHT = 21;
			const WIDTH = CELL_WIDTH * 3 + ARROW_WIDTH;

			// header of columns
			const items = [
				{
					defaults: {
						xtype: 'bcDisplayField',
						cls: 'dark-blue-field-bold-border-right-bottom',
						fieldCls: 'headers-field-white-bold',
						height: HEADER_HEIGHT
					},
					items: [
						{
							xtype: 'hdsmVbMonitorJvz',
							cls: 'menu-of-jvz',
							fieldCls: ''
						},
						{
							value: HDSM.i18n.text.STUFE,
							width: CELL_WIDTH,
						},
						{
							xtype: 'container',
							width: CELL_WIDTH * 2,
							cls: '',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'bcDisplayField',
									/* LPTASK solan 02-Apr-19 15:19  Year dynamic */
									value: HDSM.i18n.text.JVZ + ' ' + 2019,
									cls: 'dark-blue-field-bold-border-right-bottom',
									fieldCls: 'headers-field-white-bold',
									margin: 0,
									flex: 1,
									height: CELL_HEIGHT
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									height: CELL_HEIGHT,
									flex: 1,
									defaults: {
										xtype: 'bcDisplayField',
										cls: 'dark-blue-field-bold-border-right-bottom',
										fieldCls: 'headers-field-white-bold',
										margin: 0,
										flex: 1,
										width: CELL_WIDTH,
										height: CELL_HEIGHT
									},
									items: [
										{ value: BC.i18n.text.common.common.from.TEXT },
										{ value: BC.i18n.text.common.common.to.TEXT }
									]
								}
							]
						}
					]
				}
			];

			const controller = this.lookupController();
			const vm = this.lookupViewModel();
			const indexStufeJvz = vm.get('einstufungData').rowIndexToSelect;

			// add all rows
			for (let idx = 0; idx < rowCount; idx++) {
				let rowData = controller.getJvzDataForRow(idx);

				if (!Ext.isEmpty(rowData)) {
					items.push({
						defaults: {
							height: CELL_HEIGHT - 2,
							width: CELL_WIDTH,
						},
						items: [
							{
								xtype: 'container',
								layout: 'fit',
								width: ARROW_WIDTH,
								items: [
									{
										xtype: 'bcDisplayField',
										cls: 'jvz-field bgwhite-arrow-right',
										fieldCls: 'jvz-field-bold',
										hidden: indexStufeJvz !== idx,
										bind: {
											value: HDSM.i18n.text.IHR_JVZ + ' ' + '{einstufungData.jvzVereinbart}',
										},
									}
								]
							},
							{
								xtype: 'container',
								layout: 'fit',
								items: [
									{
										xtype: 'bcDisplayField',
										fieldCls: 'einstufung-field-' + (indexStufeJvz === idx ? 'active' : 'hidden'),
										cls: 'blue-grid-field-' + (idx % 2 ? 'odd' : 'even') /*+ (idx === indexStufeJvz ? '-activeRow' : '')*/,
										bind: {
											value: '{einstufungData.vbMonitorJvzStufe.vbMonitorJvzStufe.' + idx + '.name}',
											userCls: '{jvzRow' + idx + '}'
										}
									}
								]
							}, {
								xtype: 'container',
								layout: 'fit',
								width: CELL_WIDTH,
								items: [
									{
										xtype: 'bcDisplayField',
										fieldCls: 'einstufung-field-' + (indexStufeJvz === idx ? 'active' : 'hidden'),
										cls: 'blue-grid-field-' + (idx % 2 ? 'odd' : 'even') /*+ (idx === indexStufeJvz ? '-activeRow' : '')*/,
										bind: {
											value: '{einstufungData.vbMonitorJvzStufe.vbMonitorJvzStufe.' + idx + '.jvzVon}',
											userCls: '{jvzRow' + idx + '}'
										}
									}
								]
							}, {
								xtype: 'container',
								layout: 'fit',
								width: CELL_WIDTH,
								items: [
									{
										xtype: 'bcDisplayField',
										fieldCls: 'einstufung-field-' + (indexStufeJvz === idx ? 'active' : 'hidden'),
										cls: 'blue-grid-field-' + (idx % 2 ? 'odd' : 'even')/* + (idx === indexStufeJvz ? '-activeRow' : '')*/,
										bind: {
											value: '{einstufungData.vbMonitorJvzStufe.vbMonitorJvzStufe.' + idx + '.jvzBis}',
											userCls: '{jvzRow' + idx + '}'
										}
									}
								]
							}
						]
					});
				}
			}
			fieldset.add({
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				width: WIDTH + 10,
				height: rowCount * CELL_HEIGHT + 70,
				padding: 5,
				defaults: {
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					width: WIDTH
				},
				items: items
			});
		}
	}

});
