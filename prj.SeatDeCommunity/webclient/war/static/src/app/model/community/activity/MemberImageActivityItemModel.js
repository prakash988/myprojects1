// Generated on 07.12.2016 10:23:42

Ext.define('SDSC.model.community.activity.MemberImageActivityItemModel', {
	extend: 'SDSC.modelGen.community.activity.MemberImageActivityItemOTOModel',

	requires: [
		'SDSC.model.community.member.MemberInfoModel',
		'SDSC.modelGen.community.activity.MemberImageActivityItemOTOModel'
	],

	hasOne: {
		name: SDSC.modelGen.community.activity.MemberImageActivityItemOTOModel.metadata.member.name,
		model: 'SDSC.model.community.member.MemberInfoModel'
	}
});