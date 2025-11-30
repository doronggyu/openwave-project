package com.openwave.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.openwave.dto.company.CompanyDTO;
import com.openwave.dto.company.CompanyListItemDTO;
import com.openwave.dto.company.CompanyNameResponse;
import com.openwave.dto.company.FieldTagDTO;
import com.openwave.dto.company.InvestmentDTO;
import com.openwave.dto.company.InvestorDTO;
import com.openwave.dto.company.ServiceDTO;
import com.openwave.dto.company.StartupDTO;

@Mapper
public interface CompanyMapper {

	List<CompanyListItemDTO> findCompanyList(
			@Param("type") String type,
			@Param("size") int size,
			@Param("offset") int offset
	);
	
	int countCompanyList(String type);
	

    String findCompanyNameById(Long companyId);

    CompanyNameResponse findMyCompanyName(Long memberId);
    
    CompanyDTO getCompany(Long companyId);

    StartupDTO getStartup(Long companyId);
    
    List<ServiceDTO> getServices(Long companyId);
    
    InvestorDTO getInvestor(Long companyId);

    List<String> getDomainTags(Long companyId);
    
    List<String> getTechTags(Long companyId);
    
    List<String> getStageTags(Long companyId);

    List<InvestmentDTO> getInvestments(Long companyId);
    
    List<FieldTagDTO> findAllTags();
    
    int insertCompany(CompanyDTO company);

    int insertInvestor(
            @Param("companyId") Long companyId,
            @Param("scale") String scale
    );

    int insertCompanyTag(
            @Param("companyId") Long companyId,
            @Param("tagId") Long tagId
    );
}
