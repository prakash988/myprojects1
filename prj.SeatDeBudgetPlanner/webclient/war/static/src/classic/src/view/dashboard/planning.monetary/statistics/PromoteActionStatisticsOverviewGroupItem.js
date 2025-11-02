/**
 * Promote Action Statistics Overview - GroupItem
 * - represents onw data row in the portlet
 *
 * @author petr.darbujan
 * @since 04.04.2023
 */
Ext.define('SDBP.view.dashboard.planning.monetary.statistics.PromoteActionStatisticsOverviewGroupItem', {
	extend: 'BC.component.form.DisplayField',
	alias: 'widget.sdbpPromoteActionStatisticsOverviewGroupItem',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils'
	],

	/**
	 * @cfg {SDBP.planning.monetary.action.statistics.PromoteActionStatisticsOverviewGroupItemOTO} value
	 */

	cls: 'right-aligned-displayField',
	allowAutoRenderer: false,

	/**
	 * @param {SDBP.planning.monetary.action.statistics.PromoteActionStatisticsOverviewGroupItemOTO} value
	 * @returns {String}
	 */
	renderer: function (value) {
		let r = '';
		if (value) {
			r += this.warningItemLink(value.redWarningItem);
			r += ' / ';
			r += '<div style="display:inline-block;width:40px;">' + this.warningItemLink(value.yellowWarningItem) + '</div>';
		}
		return r;
	},

	/**
	 * @private
	 * @param {SDBP.planning.monetary.action.statistics.PromoteActionStatisticsOverviewItemOTO} warningItem
	 * @return {String}
	 */
	warningItemLink: function (warningItem) {
		return (warningItem)
			? (BC.utils.BehaviorUtils.isEnabled(warningItem.viewPromoteActionListPermissionLevel))
				? BC.utils.LinkUtils.generateLink(
					Ext.util.Format.number(warningItem.promoteActionCount, BC.utils.NumberUtils.formats.INTEGER),
					() => {
						SDBP.MainTabPanel.openPromoteActionBrowseTab(warningItem.promoteActionGridViewType)
					})
				: Ext.util.Format.number(warningItem.promoteActionCount, BC.utils.NumberUtils.formats.INTEGER)
			: '';
	}
});