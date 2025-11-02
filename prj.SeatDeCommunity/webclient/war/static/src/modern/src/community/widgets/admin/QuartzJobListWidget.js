/**
 *
 * @author simon.kohout
 * @since 02.04.2019
 */
Ext.define('SDSC.community.widgets.admin.QuartzJobListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscQuartzJobListWidget',

	requires: [
		'BC.grid.Grid',
		'BC.utils.BehaviorUtils',
		'BC.utils.ComponentConstants',
		'BCQRZ.i18n',
		'BCQRZ.modelGen.job.QuartzJobItemOTOModel',
		'Ext.grid.column.Boolean',
		'Ext.grid.column.Date',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	viewModel: { type: 'sdscQuartzJobListWidgetViewModel' },
	controller: 'sdscQuartzJobListWidgetController',

	title: SDSC.i18n.text.QUARTZ_JOBS,

	listeners: {
		refresh: 'onRefresh'
	},

	flex: { grow: 1 },
	layout: 'vbox',

	getQuartzJobDialog: function () {
		if (!this.quartzJobDialog || this.quartzJobDialog.isDestroyed) {
			this.quartzJobDialog = this.add({
				xtype: 'sdscQuartzJobDialog',
				listeners: {
					dataChanged: 'onRefresh'
				}
			});
		}
		return this.quartzJobDialog;
	},

	items: [
		{
			xtype: 'bcGrid',
			ui: 'seasc-grid',
			bind: {
				store: '{quartzJobListStore}'
			},
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			minHeight: 100,
			listeners: {
				childtap: 'onJobClick'
			},
			columns: function () {
				var otof = BCQRZ.modelGen.job.QuartzJobItemOTOModel.metadata;

				return [{
					text: BCQRZ.i18n.text.KEY3,
					dataIndex: otof.jobName.name,
					flex: { grow: 1 }
				}, {
					xtype: 'booleancolumn',
					text: BCQRZ.i18n.text.KEY6,
					dataIndex: otof.jobActive.name,
					trueText: SDSC.i18n.text.KEY103,
					falseText: SDSC.i18n.text.KEY192
				}, {
					text: BCQRZ.i18n.text.KEY11,
					dataIndex: otof.priority.name
				}, {
					text: BCQRZ.i18n.text.KEY2,
					dataIndex: otof.jobState.name,
					renderer: 'keyValueRenderer'
				}, {
					text: BCQRZ.i18n.text.KEY8,
					flex: { grow: 2 },
					dataIndex: otof.jobDescription.name
				}, {
					xtype: 'datecolumn',
					text: BCQRZ.i18n.text.KEY9,
					dataIndex: otof.previousFireTime.name,
					format: BC.utils.ComponentConstants.dateFormat.dateTime
				}, {
					xtype: 'datecolumn',
					text: BCQRZ.i18n.text.KEY10,
					dataIndex: otof.nextFireTime.name,
					format: BC.utils.ComponentConstants.dateFormat.dateTime
				}, {
					text: BCQRZ.i18n.text.KEY7,
					width: 150,
					dataIndex: otof.cronExpression.name
				}, {
					width: 20,
					align: 'center',
					renderer: function (value, rec, col, cell) {
						if (rec && BC.utils.BehaviorUtils.behaviors.ENABLED.name === rec.get(BCQRZ.modelGen.job.QuartzJobItemOTOModel.metadata.quartzJobExecutionPermissionLevel.name)) {
							cell.setTools({
								jobExecute: {
									iconCls: 'x-fal fa-bolt',
									tooltip: 'Toggle Favorites',
									handler: function (grid, context) {
										var r = context.record,
											controller = grid.lookupController(false);

										controller.onJobExecute(r.getId());
									}
								}
							});
						}
					}
				}
				];
			}()
		}]
});
