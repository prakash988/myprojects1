/**
 * Button Authorization Ranking Group
 *
 * @author bretislav.kindl
 * @since 25.08.2022
 */
Ext.define('PSAFS.component.dataViewer.AuthorizationRankingGroupDataViewer', {
	extend: 'Ext.Component',
	alias: 'widget.psafsAuthorizationRankingGroupDataViewer',

	requires: [
		'BC.utils.DateUtils',
		'PSAFS.IconClassMap'
	],

	height: 50,
	maxWidth: 500,
	minWidth: 250,
	cls: 'authorization-ranking-group-data-viewer',
	tpl: new Ext.XTemplate(
		'<span class="workflow-icon-outer-wrap"><i class="{[this.inputIcon(values.authorizationState)]}"></i></span>' +
		'<span class="workflow-text-wrap">' +
		'<span class="workflow-text-line">{firstLine}</span>' +
		'<span class="workflow-text-line">{secondLine}</span>' +
		'</span>'
		,{
			formatDate: function(value){
				return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
			},
			inputIcon: function (value){
				return PSAFS.IconClassMap.BCnFinancialApprovalAuthorizationState.items[value].iconClass
			}
		}),
});