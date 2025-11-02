/**
 * table for bonus-Stufe
 *
 * @author solan
 * @since 09-Apr-19
 */
Ext.define('HDSM.view.vbmonitor.detail.einstufung.VbMonitorBonusStufeTable', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.hdsmVbMonitorBonusStufeTable',
	requires: [
		'BC.component.form.DisplayField',
		'Ext.form.FieldSet',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.layout.Fit',
		'HDSM.EnumMetadata',
		'HDSM.i18n'
	],

	cls: 'field-set-background',
	reference: 'bonusFieldset',
	items: [],
	listeners: {
		drawTable: function (fieldset, columnCount) {
			const CELL_WIDTH = 120;
			const HEADER_HEIGHT = 75;
			const CELL_HEIGHT = 21;
			const ABOVE_HEADER_HEIGHT = CELL_HEIGHT * 7;
			const WIDTH = CELL_WIDTH * 6;
			const items = [];

			// rows above header with arrow
			const controller = this.lookupController();
			const rowBonusLength = controller.getBunusHeaderLength();
			const rowBonusArrows = [];

			for (let i = 0; i < rowBonusLength; i++) {
				rowBonusArrows.push({
					xtype: 'container',
					margin: '20 0 0 0 ',
					cls: '',
					layout: {
						type: 'vbox'
					},
					defaults: {
						height: CELL_HEIGHT,
						width: CELL_WIDTH,
					},
					items: [
						{
							xtype: 'container',
							cls: '',
							layout: {
								align: 'stretch'
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							items: [
								{
									xtype: 'bcDisplayField',
									bind: {
										value: '{zielLabel' + i + '}',
										userCls: '{labelRowCls' + i + '}'
									}
								}
							]
						}, {
							xtype: 'container',
							cls: '',
							layout: {
								align: 'stretch'
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							items: [
								{
									xtype: 'bcDisplayField',
									bind: {
										value: '{ziel' + i + '}',
										userCls: '{valueRowCls' + i + '}'
									}
								}
							]
						},
						{
							xtype: 'container',
							cls: '',
							layout: {
								align: 'stretch'
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							items: [
								{
									xtype: 'bcDisplayField',
									bind: {
										value: '{istLabel' + i + '}',
										userCls: '{labelRowCls' + i + '}'
									}
								}
							]
						},
						{
							xtype: 'container',
							cls: '',
							layout: {
								align: 'stretch'
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							bind: {
								userCls: '{valueRowCls' + i + '}'
							},
							items: [
								{
									xtype: 'bcDisplayField',
									userCls: 'istBonusValue',
									bind: {
										value: '{ist' + i + '}'
									}
								}
							]
						},
						{
							xtype: 'container',
							cls: '',
							layout: {
								align: 'stretch'
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							items: [
								{
									xtype: 'bcDisplayField',
									bind: {
										value: '{erreichungLabel' + i + '}',
										userCls: '{labelRowCls' + i + '}'
									}
								}
							]
						},
						{
							xtype: 'container',
							cls: '',
							layout: {
								align: 'stretch'
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							items: [
								{
									xtype: 'bcDisplayField',
									bind: {
										value: '{erreichung' + i + '}',
										userCls: '{valueRowCls' + i + '}'
									}
								}
							]
						},
						{
							xtype: 'container',
							cls: '',
							layout: {
								type: 'vbox',
							},
							defaults: {
								height: CELL_HEIGHT,
								width: CELL_WIDTH,
							},
							items: [
								{
									xtype: 'container',
									cls: '',
									layout: {
										align: 'stretch'
									},
									defaults: {
										height: CELL_HEIGHT,
										width: CELL_WIDTH,
									},
									items: [
										{
											xtype: 'bcDisplayField',
											bind: {
												userCls: '{arrowRowCls' + i + '}'
											}
										}
									]
								}
							]
						}
					]
				})
			}

			items.push({
				defaults: {
					height: CELL_HEIGHT * 7,
					width: CELL_WIDTH
				},
				items: rowBonusArrows
			});

			// header of columns
			const headerItems = {
				defaults: {
					xtype: 'bcDisplayField',
					cls: 'dark-blue-field-bold-border-right-bottom',
					fieldCls: 'headers-field-white-bold',
					height: HEADER_HEIGHT / 2
				},
				items: [
					{
						xtype: 'container',
						width: CELL_WIDTH * 6,
						cls: '',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcDisplayField',
								value: HDSM.i18n.text.BONUS_TEXT,
								cls: 'dark-blue-field-bold-border-right-bottom',
								fieldCls: 'headers-field-white-bold',
								margin: 0,
								flex: 1,
								height: HEADER_HEIGHT / 2
							}
						]
					}]
			};

			items.push(headerItems);

			// add Bonus rows
			const vm = this.lookupViewModel();
			const indexStufeJvz = vm.get('einstufungData').rowIndexToSelect;
			const rowItems = [];

			for (let idx = 0; idx < columnCount; idx++) {
				const rowsData = controller.getRowsInColumnBonusData(idx);
				const columnBonusItems = [];

				columnBonusItems.push({
					xtype: 'container',
					layout: 'fit',
					height: HEADER_HEIGHT / 2,
					width: CELL_WIDTH,
					items: [
						{
							xtype: 'bcDisplayField',
							cls: 'dark-blue-field-bold-border-right-bottom',
							fieldCls: 'headers-field-white-bold',
							bind: {
								value: '{einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList.' + idx + '.name}'
							}
						}
					]
				});

				for (let i = 0; i < rowsData.values.length; i++) {
					columnBonusItems.push({
						xtype: 'container',
						layout: 'fit',
						userCls: i === 0 ? 'grid-field-first-column-cell' : '',
						items: [
							{
								xtype: 'bcDisplayField',
								fieldCls: 'einstufung-field-' + (i === indexStufeJvz ? 'active' : 'hidden'),
								cls: (
									rowsData.color === HDSM.EnumMetadata.vbmonitor.VbMonitorColor.constants.BLUE.name ? 'blue' : 'orange'
								) + '-grid-field-' + (i % 2 ? 'odd' : 'even'),
								bind: {
									value: '{einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList.' + idx + '.values.' + i + '}',
									userCls: '{rowBonusCls' + i + idx + '}'
								},
								renderer: 'onRendererFormatValueToPercent'
							}
						]
					})
				}

				if (!Ext.isEmpty(rowsData)) {
					rowItems.push({
						items: [
							{
								layout: {
									type: 'vbox'
								},
								defaults: {
									xtype: 'container',
									height: CELL_HEIGHT - 2,
									width: CELL_WIDTH,
								},
								items: columnBonusItems
							}
						]
					});
				}
			}
			items.push({
					items: rowItems
				}
			);
			// bonus Arrows
			for (let j = 0; j < rowBonusLength - 2; j++) {
				const rowUnderBonusArrows = [];
				// i = index of column
				for (let i = 0; i < rowBonusLength; i++) {
					rowUnderBonusArrows.push({
						xtype: 'container',
						layout: {
							type: 'hbox',
							align: 'stretch'
						},
						userCls: 'nextBonusValue',
						defaults: {
							height: CELL_HEIGHT,
							width: CELL_WIDTH / 2,
						},
						items: [
							{
								xtype: 'bcDisplayField',
								bind: {
									userCls: '{underLeft' + j + i + '}',
									value: '{underLeftValueLvl' + j + i + '}'
								}
							},
							{
								xtype: 'bcDisplayField',
								bind: {
									userCls: '{underRight' + j + i + '}'
								}
							}
						]
					})
				}

				items.push({
					defaults: {
						height: CELL_HEIGHT,
						width: CELL_WIDTH,
					},
					items: rowUnderBonusArrows
				});
			}
			fieldset.add({
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				width: WIDTH + 10,
				height: columnCount * CELL_HEIGHT + (21 - 2) * CELL_HEIGHT + HEADER_HEIGHT + ABOVE_HEADER_HEIGHT + 10,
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