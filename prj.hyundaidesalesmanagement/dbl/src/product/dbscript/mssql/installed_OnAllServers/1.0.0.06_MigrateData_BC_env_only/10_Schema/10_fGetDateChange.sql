/****** Object:  UserDefinedFunction [dbo].[fGetDateChange]    Script Date: 18.03.2019 15:43:11 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE function [dbo].[fGetDateChange]
(
	 @dateIns datetime
	,@dateUpd datetime
	,@dateDel datetime
)
returns datetime
as
begin

	declare @result datetime
	
	set @result = @dateIns
	
	if (@dateUpd is not null and @dateUpd > @result)
		set @result = @dateUpd
		
	if (@dateDel is not null and @dateDel > @result)
		set @result = @dateDel
	
	return @result
end
GO


