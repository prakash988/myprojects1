/**
 * bcschSchedulerPanel override with support of columns text selection
 *
 * @author juraj.mosko
 * @since 05.05.2019
 */
Ext.define('HDSM.overrides.SchedulerPanel', {
	override: 'BCSCH.SchedulerPanel',

	initComponent: function () {
		if (this.viewConfig) {
			this.viewConfig.enableTextSelection = true;
		}
		this.callParent(arguments);
	}
});