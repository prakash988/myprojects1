/**
 *
 * @author adam.dressler
 * @since 08.01.2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionInformationWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscCompetitionInformationWidget',

	requires: [
		'Ext.layout.Fit'
	],

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.COMPETITION_INFORMATION.name,
	layout: 'fit',

	cls: 'widget-panel sdsc-competition-info',

	viewModel: { type: 'sdscCompetitionInformationWidgetViewModel' },

	/**
	 *
	 * @param {SDSC.competition.common.CompetitionContextDataOTO} newContextData
	 */
	applyWidgetContextData: function (newContextData) {

		const vm = this.getViewModel();
		vm.set('competitionCode',  newContextData.competitionCode);
		vm.set('competitionId', newContextData.competitionId);

		return newContextData;
	},

	items: [
		{
			xtype: 'sdscCompetitionInformationSSE2019',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'SSE2019'}"
			}
		},
		{
			xtype: 'sdscCupraCompetitionInformationDetail',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'SCA2019'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationC2019',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'C2019'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationC2020',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'C2020'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationC2021',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'C2021'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationSCS2022',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'SCS2022'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationSCR2022',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'SCR2022'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationC2022',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'C2022'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationCC2023',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'CC2023'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationCS2023',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'CS2023'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationSCR2023',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'SCR2023'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationCS2024',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'CS2024'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationCC2024',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'CC2024'}"
			}
		},
		{
			xtype: 'sdscCompetitionInformationSCA2024',
			hidden: true,
			bind: {
				hidden: "{competitionCode !== 'SCA2024'}"
			}
		}
	]
});